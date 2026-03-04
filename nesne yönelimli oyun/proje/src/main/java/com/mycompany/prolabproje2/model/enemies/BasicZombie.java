// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.model.enemies;


public class BasicZombie extends Enemy{
        
        public BasicZombie(String id) {
                super(id,50,50,0,false,10,5);
        }
        
        @Override 
        public String getTypeName() {
                return "BasicZombie";
        }
}
