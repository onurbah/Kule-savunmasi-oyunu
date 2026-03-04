// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class MainMenu extends JPanel {

        private Image bgImage;
        private Font titleFont;
        private GameButton btnPlay, btnQuit;
        private JFrame parentFrame;

        public MainMenu(JFrame frame) {
                this.parentFrame = frame;
                this.setPreferredSize(new Dimension(800, 800));
                this.setLayout(null);

                try {
                        bgImage = new ImageIcon("assets/scene.png").getImage();
                        File fontFile = new File("assets/font.ttf");
                        if (fontFile.exists()) {
                                titleFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                        } else {
                                titleFont = new Font("Monospaced", Font.BOLD, 20);
                        }
                } catch (Exception e) {
                        titleFont = new Font("Monospaced", Font.BOLD, 20);
                }

                Color btnColor = new Color(139, 69, 19);

                btnPlay = new GameButton("PLAY GAME", btnColor, titleFont);
                btnQuit = new GameButton("QUIT", btnColor, titleFont);

                btnPlay.setBounds(250, 400, 300, 60);
                btnQuit.setBounds(250, 500, 300, 60);

                btnPlay.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                startGame();
                        }
                });

                btnQuit.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                                System.exit(0);
                        }
                });

                this.add(btnPlay);
                this.add(btnQuit);
                com.mycompany.prolabproje2.utils.SoundManager.getInstance().playBackgroundMusic("mainmenu.wav");
        }

        private void startGame() {
                parentFrame.remove(this);
                GamePanel gamePanel = new GamePanel(parentFrame); 
                parentFrame.add(gamePanel);
                parentFrame.revalidate();
                parentFrame.repaint();
                gamePanel.requestFocusInWindow();
        }

        @Override
        protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (bgImage != null) {
                        g2d.drawImage(bgImage, 0, 0, 800, 800, null);
                } else {
                        g2d.setColor(Color.DARK_GRAY);
                        g2d.fillRect(0, 0, 800, 800);
                }

                g2d.setColor(new Color(0, 0, 0, 150));
                g2d.fillRect(0, 0, 800, 800);

                drawTitle(g2d);
        }

        private void drawTitle(Graphics2D g2d) {
                Font fontMain = titleFont.deriveFont(Font.BOLD, 65f);
                Font fontSub = titleFont.deriveFont(Font.BOLD, 30f);

                String title1 = "WASTELAND";
                String title2 = "DEFENSE";
                String sub = "THE LAST STAND";

                drawOutlinedText(g2d, title1, 180, fontMain, new Color(200, 80, 20), Color.BLACK);
                drawOutlinedText(g2d, title2, 250, fontMain, new Color(200, 80, 20), Color.BLACK);
                drawOutlinedText(g2d, sub, 310, fontSub, new Color(255, 140, 0), Color.BLACK);
        }

        private void drawOutlinedText(Graphics2D g2d, String text, int y, Font font, Color innerColor, Color outlineColor) {
                g2d.setFont(font);
                FontMetrics fm = g2d.getFontMetrics();
                int x = (800 - fm.stringWidth(text)) / 2;

                g2d.setColor(outlineColor);
                g2d.drawString(text, x - 3, y - 3);
                g2d.drawString(text, x + 3, y - 3);
                g2d.drawString(text, x - 3, y + 3);
                g2d.drawString(text, x + 3, y + 3);

                g2d.setColor(innerColor);
                g2d.drawString(text, x, y);
        }
}