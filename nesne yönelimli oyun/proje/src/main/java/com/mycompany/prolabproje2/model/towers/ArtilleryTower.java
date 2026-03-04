// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.towers;
import java.util.List;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import com.mycompany.prolabproje2.utils.GameLogger;

public class ArtilleryTower extends Tower {

        private static final double EXPLOSION_RADIUS = 75.0;

        public ArtilleryTower(String id) {
                super(id, 20, 200, 3, 75);
        }

        @Override
        public void attack(List<Enemy> enemies, long currentTimeMillis) {
                if (currentTimeMillis - lastFireTime < fireRate * 1000) {
                        return;
                }

                Enemy mainTarget = null;

                for (Enemy e : enemies) {
                        double distance = this.location.distance(e.getLocation());
                        if (!e.isDead() && !e.isFlying() && distance <= this.range) {
                                if (mainTarget == null) {
                                        mainTarget = e;
                                } else {
                                        if (e.getCurrentWaypointIndex() > mainTarget.getCurrentWaypointIndex()) {
                                                mainTarget = e;
                                        }
                                }
                        }
                }

                if (mainTarget != null) {
                        GameLogger.getInstance().log("Kule '" + id + "' (Topçu) ateşledi! Merkez Hedef: " + mainTarget.getId());

                        for (Enemy e : enemies) {
                                if (!e.isDead() && !e.isFlying()) {
                                        double distanceToTarget = mainTarget.getLocation().distance(e.getLocation());

                                        if (distanceToTarget <= EXPLOSION_RADIUS) {
                                                double netDamage = calculateNetDamage(e, this.damage);
                                                e.takeDamage(netDamage);

                                                GameLogger.getInstance().log("  -> Alan Etkisi! Vurulan: " + e.getId() + " | Hasar: " + String.format("%.2f", netDamage));
                                        }
                                }
                        }
                        lastFireTime = currentTimeMillis;
                }
        }
}