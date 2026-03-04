// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.enemies;

import com.mycompany.prolabproje2.utils.Vector2D;
import java.util.List;

public abstract class Enemy {

        protected String id;
        protected double hp;
        protected double maxHp;
        protected double speed;
        protected int armor;
        protected int reward;
        protected int damageToPlayer;
        protected boolean isFlying;
        protected Vector2D location;

        protected boolean isSlowed = false;
        protected long slowStartTime = 0;
        
        // Hasar efekti icin zamanlayici
        protected long lastDamageTime = 0;

        protected int currentWaypointIndex = 0;

        // direction: 0=right, 1=left, 2=up, 3=down
        protected int direction = 0;

        public Enemy(String id, double hp, double speed, int armor, boolean isFlying, int reward, int damageToPlayer) {
                this.id = id;
                this.hp = hp;
                this.maxHp = hp;
                this.speed = speed;
                this.armor = armor;
                this.reward = reward;
                this.damageToPlayer = damageToPlayer;
                this.isFlying = isFlying;
                this.location = new Vector2D(0, 0);
        }

        public void move(List<Vector2D> path) {
                if (currentWaypointIndex >= path.size()) {
                        return;
                }

                switch (currentWaypointIndex) {
                        case 0: direction = 0; break; 
                        case 1: direction = 0; break; 
                        case 2: direction = 3; break; 
                        case 3: direction = 1; break; 
                        case 4: direction = 3; break; 
                        case 5: direction = 0; break; 
                        case 6: direction = 2; break; 
                        case 7: direction = 0; break; 
                        default: direction = 0; break;
                }

                Vector2D target = path.get(currentWaypointIndex);
                double distanceToTarget = this.location.distance(target);
                double step = getSpeed() * 0.1;

                if (distanceToTarget <= step) {
                        this.location.setX(target.getX());
                        this.location.setY(target.getY());
                        currentWaypointIndex++;
                } else {
                        double dx = target.getX() - this.location.getX();
                        double dy = target.getY() - this.location.getY();
                        double angle = Math.atan2(dy, dx);
                        double moveX = step * Math.cos(angle);
                        double moveY = step * Math.sin(angle);
                        this.location.setX(this.location.getX() + moveX);
                        this.location.setY(this.location.getY() + moveY);
                }
        }

        public int getDirection() {
                return direction;
        }

        public boolean hasReachedEnd(List<Vector2D> path) {
                return currentWaypointIndex >= path.size();
        }

        public void takeDamage(double amount) {
                this.hp -= amount;
                this.lastDamageTime = System.currentTimeMillis(); 
                if (hp <= 0) {
                        hp = 0;
                }
        }
        
        public boolean isTakingDamage() {
                return (System.currentTimeMillis() - lastDamageTime) < 200;
        }

        public boolean isDead() {
                return this.hp <= 0;
        }

        public String getId() {
                return id;
        }

        public double getHp() {
                return hp;
        }

        public double getMaxHp() {
                return maxHp;
        }

        public int getArmor() {
                return armor;
        }

        public boolean isFlying() {
                return isFlying;
        }

        public int getReward() {
                return reward;
        }

        public Vector2D getLocation() {
                return location;
        }

        public int getDamageToPlayer() {
                return damageToPlayer;
        }

        public double getSpeed() {
                if (isSlowed && (System.currentTimeMillis() - slowStartTime > 3000)) {
                        isSlowed = false;
                }

                if (isSlowed) {
                        return speed / 2.0;
                } else {
                        return speed;
                }
        }

        public void setSlowed(boolean slowed) {
                this.isSlowed = slowed;
                if (slowed) {
                        this.slowStartTime = System.currentTimeMillis();
                }
        }
        
        public boolean isSlowed() {
                if (isSlowed && (System.currentTimeMillis() - slowStartTime > 3000)) {
                        isSlowed = false;
                }
                return isSlowed;
        }

        public void setLocation(double x, double y) {
                this.location.setX(x);
                this.location.setY(y);
        }

        public abstract String getTypeName();
        
        public int getCurrentWaypointIndex() {
                return currentWaypointIndex;
        }
}