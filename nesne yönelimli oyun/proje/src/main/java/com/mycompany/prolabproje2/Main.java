// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2;

import com.mycompany.prolabproje2.ui.MainMenu;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

        public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> {
                        JFrame frame = new JFrame("PROJE II: WASTELAND DEFENSE");
                        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        frame.setResizable(false);
                        frame.setSize(800, 830);

                        MainMenu menu = new MainMenu(frame);
                        frame.add(menu);

                        frame.setLocationRelativeTo(null);
                        frame.setVisible(true);
                });
        }
}