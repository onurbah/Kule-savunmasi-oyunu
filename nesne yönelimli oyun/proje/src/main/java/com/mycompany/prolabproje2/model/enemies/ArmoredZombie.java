// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.enemies;
import java.util.Random;

public class ArmoredZombie extends Enemy {

        public ArmoredZombie(String id) {
                super(id,75,25,new Random().nextInt(51) + 50,false,20,10);
        }
        
        @Override
        public String getTypeName() {
                return "ArmoredZombie";
        }
}
