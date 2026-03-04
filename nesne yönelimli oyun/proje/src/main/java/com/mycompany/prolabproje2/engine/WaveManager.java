// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.engine;

import com.mycompany.prolabproje2.model.enemies.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WaveManager {

        private List<Enemy> pendingEnemies;
        private int currentWaveNumber = 0;
        private int totalWaves = 2;
        private Random random;

        public WaveManager() {
                this.pendingEnemies = new ArrayList<>();
                this.random = new Random();
        }

        public void prepareNextWave() {
                currentWaveNumber++;
                pendingEnemies.clear();

                if (currentWaveNumber == 1) {
                        pendingEnemies.add(new BasicZombie("Standart-ID101"));
                        pendingEnemies.add(new BasicZombie("Standart-ID102"));
                        pendingEnemies.add(new ArmoredZombie("Zirhli-ID103"));
                        pendingEnemies.add(new ZombieRaven("Ucan-ID104"));
                } else if (currentWaveNumber == 2) {
                        int totalEnemyCount = random.nextInt(6) + 5;

                        pendingEnemies.add(new BasicZombie("Standart-ID201"));
                        pendingEnemies.add(new ArmoredZombie("Zirhli-ID202"));
                        pendingEnemies.add(new ZombieRaven("Ucan-ID203"));

                        for (int i = 3; i < totalEnemyCount; i++) {
                                int randomType = random.nextInt(3);
                                String idSuffix = "-ID20" + (i + 1);

                                if (randomType == 0) {
                                        pendingEnemies.add(new BasicZombie("Standart" + idSuffix));
                                } else if (randomType == 1) {
                                        pendingEnemies.add(new ArmoredZombie("Zirhli" + idSuffix));
                                } else {
                                        pendingEnemies.add(new ZombieRaven("Ucan" + idSuffix));
                                }
                        }
                }
        }

        public Enemy spawnEnemy() {
                if (!pendingEnemies.isEmpty()) {
                        return pendingEnemies.remove(0);
                }
                return null;
        }

        public boolean isSpawningFinished() {
                return pendingEnemies.isEmpty();
        }

        public boolean isGameOver() {
                return currentWaveNumber >= totalWaves && pendingEnemies.isEmpty();
        }

        public int getCurrentWaveNumber() {
                return currentWaveNumber;
        }
}