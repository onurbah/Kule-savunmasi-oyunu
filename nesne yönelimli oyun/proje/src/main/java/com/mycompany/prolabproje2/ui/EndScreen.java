// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class EndScreen extends JPanel {

        private JFrame parentFrame;
        private Image bgImage;
        private Font titleFont;
        private boolean isVictory;
        private int waveReached;

        public EndScreen(JFrame frame, boolean isVictory, int waveReached) {
                this.parentFrame = frame;
                this.isVictory = isVictory;
                this.waveReached = waveReached;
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
                
                if (isVictory) {
                        com.mycompany.prolabproje2.utils.SoundManager.getInstance().playBackgroundMusic("victory.wav");
                } else {
                        com.mycompany.prolabproje2.utils.SoundManager.getInstance().playBackgroundMusic("loss.wav");
                }
                setupUI();
        }

        private void setupUI() {
                Color btnColor = new Color(139, 69, 19);
                GameButton btnRestart = new GameButton("MAIN MENU", btnColor, titleFont);
                GameButton btnQuit = new GameButton("QUIT GAME", btnColor, titleFont);

                btnRestart.setBounds(250, 450, 300, 60);
                btnQuit.setBounds(250, 550, 300, 60);

                btnRestart.addActionListener(e -> {
                        parentFrame.remove(this);
                        MainMenu menu = new MainMenu(parentFrame);
                        parentFrame.add(menu);
                        parentFrame.revalidate();
                        parentFrame.repaint();
                });

                btnQuit.addActionListener(e -> System.exit(0));

                this.add(btnRestart);
                this.add(btnQuit);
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

                g2d.setColor(new Color(0, 0, 0, 200));
                g2d.fillRect(0, 0, 800, 800);

                drawResultText(g2d);
        }

        private void drawResultText(Graphics2D g2d) {
                String titleText;
                String subText;
                Color titleColor;

                if (isVictory) {
                        titleText = "VICTORY!";
                        subText = "ALL WAVES CLEARED";
                        titleColor = new Color(50, 205, 50);
                } else {
                        titleText = "GAME OVER";
                        subText = "SURVIVED WAVES: " + (waveReached - 1);
                        titleColor = new Color(178, 34, 34);
                }

                Font fontMain = titleFont.deriveFont(Font.BOLD, 80f);
                Font fontSub = titleFont.deriveFont(Font.BOLD, 30f);

                drawOutlinedText(g2d, titleText, 250, fontMain, titleColor, Color.BLACK);
                drawOutlinedText(g2d, subText, 350, fontSub, Color.WHITE, Color.BLACK);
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