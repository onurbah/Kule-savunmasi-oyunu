// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.towers;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import com.mycompany.prolabproje2.utils.GameLogger;
import java.util.List;

public class NetThrowerTower extends Tower {

        public NetThrowerTower(String id) {
                super(id, 15, 150, 2, 70);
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
                        double netDamage = calculateNetDamage(bestTarget, this.damage);
                        bestTarget.takeDamage(netDamage);
                        bestTarget.setSlowed(true);

                        GameLogger.getInstance().log("Kule '" + id + "' (Buz) -> Hedef: " + bestTarget.getId() + " | Yavaşlatıldı!");

                        lastFireTime = currentTimeMillis;
                }
        }
}