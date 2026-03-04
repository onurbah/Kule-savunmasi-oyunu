// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.engine;

import com.mycompany.prolabproje2.model.Player;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import com.mycompany.prolabproje2.model.towers.Tower;
import com.mycompany.prolabproje2.utils.GameLogger;
import com.mycompany.prolabproje2.utils.Vector2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameEngine {

        private Player player;
        private List<Tower> towers;
        private List<Enemy> enemies;
        private List<Vector2D> path;
        private List<Rectangle> validBuildZones;

        private WaveManager waveManager;
        private boolean isWaveActive = false;

        private long lastSpawnTime = 0;
        private long currentSpawnInterval = 2000;
        private Random random;

        public GameEngine() {
                this.player = new Player();
                this.towers = new ArrayList<>();
                this.enemies = new ArrayList<>();
                this.waveManager = new WaveManager();
                this.random = new Random();

                this.path = new ArrayList<>();
                this.path.add(new Vector2D(0, 214));
                this.path.add(new Vector2D(424, 214));
                this.path.add(new Vector2D(424, 374));
                this.path.add(new Vector2D(162, 374));
                this.path.add(new Vector2D(162, 635));
                this.path.add(new Vector2D(528, 635));
                this.path.add(new Vector2D(528, 377));
                this.path.add(new Vector2D(633, 377));

                this.validBuildZones = new ArrayList<>();
                this.validBuildZones.add(new Rectangle(188, 400, 314, 215));
                this.validBuildZones.add(new Rectangle(119, 237, 279, 112));
                this.validBuildZones.add(new Rectangle(452, 145, 153, 195));

                GameLogger.getInstance().clearLog();
                GameLogger.getInstance().log("Simulasyon basladi. Baslangic Can: " + player.getHealth() + ", Para: " + player.getMoney());
        }

        public boolean buildTower(Tower newTower) {
                if (player.canAfford(newTower.getCost())) {
                        player.spendMoney(newTower.getCost());
                        towers.add(newTower);
                        GameLogger.getInstance().log("Kullanıcı, (" + newTower.getLocation().getX() + ", " + newTower.getLocation().getY() + ") konumuna '" + newTower.getId() + "' inşa etti. Kalan Para: " + player.getMoney());
                        return true;
                } else {
                        GameLogger.getInstance().log("Kule insa edilemedi! Yetersiz Bakiye. Gerekli: " + newTower.getCost() + ", Mevcut: " + player.getMoney());
                        return false;
                }
        }

        public boolean isPositionValid(int x, int y) {
                boolean inValidZone = false;

                for (Rectangle zone : validBuildZones) {
                        if (zone.contains(x, y)) {
                                inValidZone = true;
                                break;
                        }
                }

                if (!inValidZone) {
                        GameLogger.getInstance().log("HATA: Gecersiz insa alani!");
                        return false;
                }

                for (Tower t : towers) {
                        double dist = Math.sqrt(Math.pow(x - t.getLocation().getX(), 2) + Math.pow(y - t.getLocation().getY(), 2));
                        if (dist < 40) {
                                GameLogger.getInstance().log("HATA: Burasi dolu!");
                                return false;
                        }
                }

                return true;
        }

        public void startWave() {
                if (!isWaveActive && !waveManager.isGameOver()) {
                        waveManager.prepareNextWave();
                        isWaveActive = true;
                        GameLogger.getInstance().log("=== DALGA " + waveManager.getCurrentWaveNumber() + " BAŞLADI ===");
                }
        }

        public void update(long currentTimeMillis) {
                if (!isWaveActive) {
                        return;
                }

                if (!waveManager.isSpawningFinished() && (currentTimeMillis - lastSpawnTime > currentSpawnInterval)) {
                        Enemy newEnemy = waveManager.spawnEnemy();
                        if (newEnemy != null) {
                                Vector2D startPoint = path.get(0);
                                newEnemy.setLocation(startPoint.getX(), startPoint.getY());

                                enemies.add(newEnemy);
                                GameLogger.getInstance().log("-> Düşman '" + newEnemy.getId() + "' (" + newEnemy.getTypeName() + ") sahaya girdi.");
                                lastSpawnTime = currentTimeMillis;
                                currentSpawnInterval = 500 + random.nextInt(2000);
                        }
                }

                for (Enemy e : enemies) {
                        e.move(path);
                }

                for (Tower tower : towers) {
                        tower.attack(enemies, currentTimeMillis);
                }

                for (int i = enemies.size() - 1; i >= 0; i--) {
                        Enemy e = enemies.get(i);

                        if (e.isDead()) {
                                player.earnMoney(e.getReward());
                                GameLogger.getInstance().log("X Düşman '" + e.getId() + "' öldü. Ödül +" + e.getReward() + ". Toplam Para: " + player.getMoney());
                                enemies.remove(i);
                        } else if (e.hasReachedEnd(path)) {
                                player.takeDamage(e.getDamageToPlayer());
                                GameLogger.getInstance().log("!! Düşman ÜSSE ULAŞTI! '" + e.getId() + "'. Oyuncu Canı: " + player.getHealth() + " (-" + e.getDamageToPlayer() + ")");
                                enemies.remove(i);

                                if (player.isDead()) {
                                        GameLogger.getInstance().log("OYUN BİTTİ! KAYBETTİNİZ.");
                                        isWaveActive = false;
                                }
                        }
                }

                if (enemies.isEmpty() && waveManager.isSpawningFinished()) {
                        isWaveActive = false;
                        GameLogger.getInstance().log("=== Dalga " + waveManager.getCurrentWaveNumber() + " Tamamlandı. ===");

                        if (waveManager.isGameOver()) {
                                GameLogger.getInstance().log("TÜM DALGALAR TEMİZLENDİ! OYUNU KAZANDINIZ! (Kalan Can: " + player.getHealth() + ")");
                        } else {
                                GameLogger.getInstance().log("Bir sonraki dalga için hazırsınız. 'Başlat' butonuna basın.");
                        }
                }
        }

        public Player getPlayer() {
                return player;
        }

        public List<Tower> getTowers() {
                return towers;
        }

        public List<Enemy> getEnemies() {
                return enemies;
        }

        public List<Vector2D> getPath() {
                return path;
        }

        public List<Rectangle> getValidBuildZones() {
                return validBuildZones;
        }

        public boolean isWaveActive() {
                return isWaveActive;
        }

        public int getCurrentWaveNumber() {
                return waveManager.getCurrentWaveNumber();
        }
}