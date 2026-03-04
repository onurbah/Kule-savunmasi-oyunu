// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.enemies;


public class ZombieRaven extends Enemy {

        public ZombieRaven(String id) {
                super(id,50,75,0,true,15,5);
        }
        
        @Override
        public String getTypeName() {
                return "ZombieRaven";
        }
}
