// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameButton extends JButton {

        private Color normalColor;
        private Color pressedColor;
        private boolean isPressed = false;
        private boolean isHovered = false;

        private static final Color BORDER_LIGHT = new Color(200, 200, 200);
        private static final Color BORDER_DARK = new Color(30, 30, 30);
        private static final Color BORDER_BLACK = Color.BLACK;

        public GameButton(String text, Color baseColor, Font customFont) {
                super(text);

                this.normalColor = baseColor;
                this.pressedColor = baseColor.darker();

                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);

                if (customFont != null) {
                        setFont(customFont.deriveFont(Font.BOLD, 12f));
                } else {
                        setFont(new Font("Monospaced", Font.BOLD, 12));
                }

                setForeground(Color.WHITE);
                setBorder(new EmptyBorder(10, 20, 10, 20));

                addMouseListener(new MouseAdapter() {
                        @Override
                        public void mousePressed(MouseEvent e) {
                                isPressed = true;
                                repaint();
                        }

                        @Override
                        public void mouseReleased(MouseEvent e) {
                                isPressed = false;
                                repaint();
                        }

                        @Override
                        public void mouseEntered(MouseEvent e) {
                                isHovered = true;
                                setCursor(new Cursor(Cursor.HAND_CURSOR));
                                repaint();
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                                isHovered = false;
                                setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                                repaint();
                        }
                });
        }

        @Override
        protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);

                int w = getWidth();
                int h = getHeight();

                g2.setColor(BORDER_BLACK);
                g2.fillRect(0, 0, w, h);

                int innerX = 2;
                int innerY = 2;
                int innerW = w - 4;
                int innerH = h - 4;

                if (isPressed) {
                        g2.setColor(pressedColor);
                        g2.fillRect(innerX, innerY, innerW, innerH);

                        g2.setColor(BORDER_DARK);
                        g2.fillRect(innerX, innerY, innerW, 2);
                        g2.fillRect(innerX, innerY, 2, innerH);
                } else {
                        g2.setColor(normalColor);
                        g2.fillRect(innerX, innerY, innerW, innerH);

                        if (isHovered && isEnabled()) {
                                g2.setColor(new Color(255, 255, 255, 50));
                                g2.fillRect(innerX, innerY, innerW, innerH);
                        }

                        g2.setColor(BORDER_LIGHT);
                        g2.fillRect(innerX, innerY, innerW, 4);
                        g2.fillRect(innerX, innerY, 4, innerH);

                        g2.setColor(BORDER_DARK);
                        g2.fillRect(innerX, h - 6, innerW, 4);
                        g2.fillRect(w - 6, innerY, 4, innerH);

                        g2.setColor(BORDER_BLACK);
                        g2.fillRect(w - 6, h - 6, 4, 4);
                }

                if (!isEnabled()) {
                        g2.setColor(new Color(0, 0, 0, 100));
                        g2.fillRect(0, 0, w, h);
                }

                String text = getText();
                String[] lines = text.split("\n");
                FontMetrics fm = g2.getFontMetrics();
                int lineHeight = fm.getHeight();
                int totalHeight = lines.length * lineHeight;
                int startY = (h - totalHeight) / 2 + fm.getAscent();

                if (isPressed) {
                        startY += 2;
                }

                for (int i = 0; i < lines.length; i++) {
                        String line = lines[i];
                        int lineWidth = fm.stringWidth(line);
                        int startX = (w - lineWidth) / 2;

                        if (isPressed) {
                                startX += 2;
                        }

                        g2.setColor(Color.BLACK);
                        g2.drawString(line, startX + 2, startY + (i * lineHeight) + 2);

                        g2.setColor(getForeground());
                        g2.drawString(line, startX, startY + (i * lineHeight));
                }
        }
}