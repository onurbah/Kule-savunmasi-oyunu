// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.towers;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import com.mycompany.prolabproje2.model.enemies.ArmoredZombie;
import java.util.List;
import com.mycompany.prolabproje2.utils.GameLogger;

public class TurretTower extends Tower {

        public TurretTower(String id) {
                super(id, 10, 175, 1, 50);
        }

        @Override
        public void attack(List<Enemy> enemies, long currentTimeMillis) {
                if (currentTimeMillis - lastFireTime < fireRate * 1000) {
                        return;
                }

                Enemy bestTarget = null;

                for (Enemy e : enemies) {
                        double distance = this.location.distance(e.getLocation());

                        if (!e.isDead() && distance <= this.range) {
                                if (bestTarget == null) {
                                        bestTarget = e;
                                } else {
                                        if (e.getCurrentWaypointIndex() > bestTarget.getCurrentWaypointIndex()) {
                                                bestTarget = e;
                                        }
                                }
                        }
                }

                if (bestTarget != null) {
                        double currentDamage = this.damage;
                        if (bestTarget instanceof ArmoredZombie) {
                                currentDamage *= 0.5;
                        }

                        double netDamage = calculateNetDamage(bestTarget, currentDamage);
                        bestTarget.takeDamage(netDamage);

                        GameLogger.getInstance().log("Kule '" + id + "' (Okçu) -> Hedef: " + bestTarget.getId() + " | Net Hasar: " + String.format("%.2f", netDamage) + " | Kalan Can: " + String.format("%.2f", bestTarget.getHp()));

                        lastFireTime = currentTimeMillis;
                }
        }
}