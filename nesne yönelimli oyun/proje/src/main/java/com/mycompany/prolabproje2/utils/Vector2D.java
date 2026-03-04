// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.utils;


public class Vector2D {
        private double x;
        private double y;
        
        public Vector2D (double x, double y) {
                this.x = x;
                this.y = y;
        }
        
        public double distance (Vector2D other) {
                double deltaX = this.x - other.x;
                double deltaY = this.y - other.y;
                return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        }
                
        public double getX() {
                return x;
        }
        public double getY() {
                return y;
        }
        public void setX (double x) {
                this.x = x;
        }
        public void setY (double y) {
                this.y = y;
        }      
       
        public static double distanceToSegment(double pX, double pY, Vector2D v, Vector2D w) {
                double l2 = Math.pow(v.getX() - w.getX(), 2) + Math.pow(v.getY() - w.getY(), 2);
                if (l2 == 0) return Math.sqrt(Math.pow(pX - v.getX(), 2) + Math.pow(pY - v.getY(), 2));

                double t = ((pX - v.getX()) * (w.getX() - v.getX()) + (pY - v.getY()) * (w.getY() - v.getY())) / l2;
                t = Math.max(0, Math.min(1, t));

                double projX = v.getX() + t * (w.getX() - v.getX());
                double projY = v.getY() + t * (w.getY() - v.getY());

                return Math.sqrt(Math.pow(pX - projX, 2) + Math.pow(pY - projY, 2));
        }
}
