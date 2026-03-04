// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.towers;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import java.util.List;
import com.mycompany.prolabproje2.utils.Vector2D;

public abstract class Tower {
        
        protected String id;
        protected double fireRate;
        protected int cost;
        protected double damage;
        protected double range;
        protected long lastFireTime = 0;
        protected Vector2D location;
        
        Tower (String id, double damage,double range, double fireRate, int cost) {
                this.id = id;
                this.damage = damage;
                this.fireRate = fireRate;
                this.cost = cost;
                this.range = range;
                this.location = new Vector2D(0,0);
        }
        
        protected double calculateNetDamage(Enemy e, double baseDamage) {
                double reduction = e.getArmor() / (e.getArmor() + 100.0);
                return baseDamage * (1.0 - reduction);
        }
        
        public abstract void attack (List <Enemy> enemies, long currentTimeMillis);
        
                
        public String getId() {
                return id;
        }
        public double getCost() {
                return cost;
        }
        public Vector2D getLocation() {
                return location;
        }
        public double getRange() {
                return range;
        }
        
        public void setLocation(double x, double y) {
                this.location.setX(x);
                this.location.setY(y);
        }              
}
