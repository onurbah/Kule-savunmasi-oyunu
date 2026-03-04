// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model;


public class Player {
        private double health;
        private double money;
        
        public Player() {
                this.health = 100;
                this.money = 200;
        }
        
        public void takeDamage(double amount) {
                this.health -= amount;
                if (this.health < 0) {
                        this.health = 0;
                }
        }
        
        public void earnMoney(double amount) {
                this.money += amount;
        }
        
        public boolean spendMoney(double amount) {
                if (canAfford(amount)) {
                        this.money -= amount;
                        return true;
                }
                return false;
        }
        
        public boolean canAfford(double amount) {
                return this.money >= amount;
        }
        
        public boolean isDead() {
                return this.health <= 0;
        }
        
        public double getHealth() {
                return health;
        }
        public double getMoney() {
                return money;
        }
}
