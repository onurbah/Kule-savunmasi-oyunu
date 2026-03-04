// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.ui;

import com.mycompany.prolabproje2.engine.GameEngine;
import com.mycompany.prolabproje2.model.enemies.Enemy;
import com.mycompany.prolabproje2.model.towers.*;
import com.mycompany.prolabproje2.utils.Vector2D;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;

public class GamePanel extends JPanel implements ActionListener {

        private JFrame parentFrame;
        private GameEngine engine;
        private Timer gameLoopTimer;
        
        private Timer statusClearTimer; 
        
        private boolean wasWaveActive = false;
        
        private Tower selectedTowerToBuild = null;

        private Image imgScene;
        private Image imgTurret, imgArtillery, imgNet;

        private Image[] imgsBasic = new Image[4];
        private Image[] imgsArmored = new Image[4];
        private Image[] imgsFlying = new Image[4];

        private Font gameFont;

        private JLabel lblMoney, lblHealth, lblWave, lblStatus;
        private GameButton btnTurret, btnArtillery, btnNet, btnStartWave;

        public GamePanel(JFrame frame) {
                this.parentFrame = frame;
                this.engine = new GameEngine();
                this.setPreferredSize(new Dimension(800, 800));
                this.setBackground(new Color(45, 40, 35));
                this.setLayout(null);

                try {
                        imgScene = new ImageIcon("assets/scene.png").getImage();
                        imgTurret = new ImageIcon("assets/turret1.png").getImage();
                        imgArtillery = new ImageIcon("assets/artillery4.png").getImage();
                        imgNet = new ImageIcon("assets/net_thrower4.png").getImage();

                        String[] dirs = {"right", "left", "up", "down"};
                        for (int i = 0; i < 4; i++) {
                                imgsBasic[i] = new ImageIcon("assets/basic_" + dirs[i] + ".png").getImage();
                                imgsArmored[i] = new ImageIcon("assets/armored_" + dirs[i] + ".png").getImage();
                                imgsFlying[i] = new ImageIcon("assets/flying_" + dirs[i] + ".png").getImage();
                        }

                        File fontFile = new File("assets/font.ttf");
                        if (fontFile.exists()) {
                                gameFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                                ge.registerFont(gameFont);
                        } else {
                                gameFont = new Font("Monospaced", Font.BOLD, 20);
                        }
                } catch (Exception e) {
                        System.out.println("Hata: " + e.getMessage());
                        gameFont = new Font("Monospaced", Font.BOLD, 20);
                }

                setupUI();

                this.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                                handleMouseClick(e.getX(), e.getY());
                        }
                });

                gameLoopTimer = new Timer(16, this);
                gameLoopTimer.start();
        }

        private void setupUI() {
                Font labelFont = gameFont.deriveFont(Font.BOLD, 24f);

                lblHealth = createStyledLabel("HP: 100", new Color(255, 80, 80), labelFont);
                lblWave = createStyledLabel("WAVE: 0", Color.WHITE, labelFont);
                lblMoney = createStyledLabel("GOLD: 200", new Color(255, 215, 0), labelFont);

                lblHealth.setBounds(20, 10, 250, 50);
                lblWave.setBounds(300, 10, 250, 50);
                lblMoney.setBounds(550, 10, 250, 50);

                this.add(lblHealth);
                this.add(lblWave);
                this.add(lblMoney);

                Color btnColorInfo = new Color(110, 115, 125);
                Color btnColorAction = new Color(80, 160, 80);

                btnTurret = new GameButton("TURRET\n$50", btnColorInfo, gameFont);
                btnArtillery = new GameButton("ARTILLERY\n$75", btnColorInfo, gameFont);
                btnNet = new GameButton("NET GUN\n$70", btnColorInfo, gameFont);
                btnStartWave = new GameButton("START WAVE", btnColorAction, gameFont);

                int btnY = 720;
                int btnHeight = 60;
                int gap = 15;
                int btnWidthSmall = 160;
                int btnWidthLarge = 180;
                int startX = 40;

                btnTurret.setBounds(startX, btnY, btnWidthSmall, btnHeight);
                btnArtillery.setBounds(startX + btnWidthSmall + gap, btnY, btnWidthSmall, btnHeight);
                btnNet.setBounds(startX + (btnWidthSmall + gap) * 2, btnY, btnWidthSmall, btnHeight);
                btnStartWave.setBounds(startX + (btnWidthSmall + gap) * 3, btnY, btnWidthLarge, btnHeight);

                btnTurret.addActionListener(e -> selectTower("Turret"));
                btnArtillery.addActionListener(e -> selectTower("Artillery"));
                btnNet.addActionListener(e -> selectTower("Net"));
                btnStartWave.addActionListener(e -> engine.startWave());

                this.add(btnTurret);
                this.add(btnArtillery);
                this.add(btnNet);
                this.add(btnStartWave);

                lblStatus = new JLabel("");
                lblStatus.setBounds(0, 300, 800, 50);
                lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
                lblStatus.setFont(gameFont.deriveFont(Font.BOLD, 40f));
                lblStatus.setForeground(Color.WHITE);
                this.add(lblStatus);
                
                showStatusMessage("PREPARE DEFENSES", Color.YELLOW);
        }
        
        private void showStatusMessage(String message, Color color) {
                lblStatus.setText(message);
                lblStatus.setForeground(color);
                
                if (statusClearTimer != null && statusClearTimer.isRunning()) {
                        statusClearTimer.stop();
                }
                
                statusClearTimer = new Timer(2000, e -> {
                        lblStatus.setText("");
                });
                
                statusClearTimer.setRepeats(false);
                statusClearTimer.start();
        }

        @Override
        public void actionPerformed(ActionEvent e) {
                engine.update(System.currentTimeMillis());

                lblHealth.setText("HP: " + (int) engine.getPlayer().getHealth());
                lblMoney.setText("GOLD: " + (int) engine.getPlayer().getMoney());
                lblWave.setText("WAVE: " + engine.getCurrentWaveNumber());

                if (engine.getPlayer().isDead()) {
                        gameLoopTimer.stop();
                        switchToEndScreen(false);
                        return;
                }

                if (!engine.isWaveActive() && isAllWavesCleared()) {
                        gameLoopTimer.stop();
                        switchToEndScreen(true);
                        return;
                }

                
                if (engine.isWaveActive()) {
                        
                        if (!wasWaveActive) {
                                com.mycompany.prolabproje2.utils.SoundManager.getInstance().playBackgroundMusic("battle.wav");
                        }
                        
                        
                        btnStartWave.setEnabled(false);
                        btnStartWave.setText("FIGHTING...");
                        
                        btnTurret.setEnabled(false);
                        btnArtillery.setEnabled(false);
                        btnNet.setEnabled(false);
                        
                        wasWaveActive = true; 
                } else {
                        com.mycompany.prolabproje2.utils.SoundManager.getInstance().playBackgroundMusic("preparation.wav");
                        
                        
                        btnStartWave.setEnabled(true);
                        btnStartWave.setText("START WAVE");

                        
                        if (wasWaveActive) {
                                showStatusMessage("PREPARE DEFENSES", Color.YELLOW);
                                wasWaveActive = false;
                        }

                        double currentMoney = engine.getPlayer().getMoney();
                        btnTurret.setEnabled(currentMoney >= 50);
                        btnArtillery.setEnabled(currentMoney >= 75);
                        btnNet.setEnabled(currentMoney >= 70);
                }
                repaint();
        }

        private boolean isAllWavesCleared() {
                return engine.getCurrentWaveNumber() >= 2 && engine.getEnemies().isEmpty();
        }

        private void switchToEndScreen(boolean isVictory) {
                parentFrame.remove(this);
                EndScreen endScreen = new EndScreen(parentFrame, isVictory, engine.getCurrentWaveNumber());
                parentFrame.add(endScreen);
                parentFrame.revalidate();
                parentFrame.repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (imgScene != null) {
                        g2d.drawImage(imgScene, 0, 0, 800, 800, null);
                } else {
                        g2d.setColor(new Color(45, 40, 35));
                        g2d.fillRect(0, 0, 800, 800);
                }

                g2d.setColor(new Color(45, 45, 45, 220));
                g2d.fillRect(0, 0, 800, 60);
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(4));
                g2d.drawLine(0, 60, 800, 60);

                if (selectedTowerToBuild != null) {
                        g2d.setColor(new Color(0, 255, 0, 50));
                        for (Rectangle zone : engine.getValidBuildZones()) {
                                g2d.fillRect(zone.x, zone.y, zone.width, zone.height);
                                g2d.setColor(new Color(0, 255, 0, 150));
                                g2d.drawRect(zone.x, zone.y, zone.width, zone.height);
                                g2d.setColor(new Color(0, 255, 0, 50));
                        }
                }

                for (Tower t : engine.getTowers()) {
                        int x = (int) t.getLocation().getX();
                        int y = (int) t.getLocation().getY();
                        int towerSize = 70;
                        int offset = towerSize / 2;

                        if (t instanceof TurretTower) {
                                if (imgTurret != null) {
                                        g2d.drawImage(imgTurret, x - offset, y - offset, towerSize, towerSize, null);
                                }
                        } else if (t instanceof ArtilleryTower) {
                                if (imgArtillery != null) {
                                        g2d.drawImage(imgArtillery, x - offset, y - offset, towerSize, towerSize, null);
                                }
                        } else if (t instanceof NetThrowerTower) {
                                if (imgNet != null) {
                                        g2d.drawImage(imgNet, x - offset, y - offset, towerSize, towerSize, null);
                                }
                        }
                }

                for (Enemy en : engine.getEnemies()) {
                        int x = (int) en.getLocation().getX();
                        int y = (int) en.getLocation().getY();
                        int enemySize = 50;
                        int offset = enemySize / 2;

                        int dir = en.getDirection();
                        Image currentImg = null;

                        if (en.getTypeName().contains("Armored")) {
                                if (imgsArmored[dir] != null) currentImg = imgsArmored[dir];
                        } else if (en.getTypeName().contains("Raven")) {
                                if (imgsFlying[dir] != null) currentImg = imgsFlying[dir];
                        } else {
                                if (imgsBasic[dir] != null) currentImg = imgsBasic[dir];
                        }

                        if (currentImg != null) {
                                if (en.isTakingDamage()) {
                                        Image tinted = tintImage(currentImg, new Color(255, 0, 0, 150));
                                        g2d.drawImage(tinted, x - offset, y - offset, enemySize, enemySize, null);
                                } else if (en.isSlowed()) {
                                        Image tinted = tintImage(currentImg, new Color(100, 200, 255, 150));
                                        g2d.drawImage(tinted, x - offset, y - offset, enemySize, enemySize, null);
                                } else {
                                        g2d.drawImage(currentImg, x - offset, y - offset, enemySize, enemySize, null);
                                }
                        }
                        
                        drawHealthBar(g2d, en, x, y);
                }

                if (selectedTowerToBuild != null) {
                        Point p = getMousePosition();
                        if (p != null) {
                                double range = selectedTowerToBuild.getRange();
                                int r = (int) range;
                                int diameter = r * 2;
                                
                                g2d.setColor(new Color(255, 255, 255, 50)); 
                                g2d.fillOval(p.x - r, p.y - r, diameter, diameter);
                                
                                g2d.setColor(new Color(255, 255, 255, 180));
                                g2d.drawOval(p.x - r, p.y - r, diameter, diameter);

                                int size = 70;
                                g2d.setColor(new Color(255, 255, 255, 100));
                                g2d.fillOval(p.x - size / 2, p.y - size / 2, size, size);
                                g2d.setColor(Color.WHITE);

                                if (gameFont != null) {
                                        g2d.setFont(gameFont.deriveFont(12f));
                                }
                                g2d.drawString("BUILD", p.x - 20, p.y - 40);
                        }
                }
        }
        
        private BufferedImage tintImage(Image original, Color tint) {
                int w = 50;
                int h = 50;
                
                BufferedImage tinted = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g = tinted.createGraphics();
                
                g.drawImage(original, 0, 0, w, h, null);
                
                g.setComposite(AlphaComposite.SrcAtop);
                g.setColor(tint);
                g.fillRect(0, 0, w, h);
                
                g.dispose();
                return tinted;
        }

        private void drawHealthBar(Graphics2D g2d, Enemy en, int x, int y) {
                int width = 50;
                int height = 6;

                g2d.setColor(Color.RED);
                g2d.fillRect(x - 25, y - 35, width, height);

                double ratio = en.getHp() / en.getMaxHp();
                if (ratio < 0) {
                        ratio = 0;
                }
                if (ratio > 1) {
                        ratio = 1;
                }

                g2d.setColor(Color.GREEN);
                g2d.fillRect(x - 25, y - 35, (int) (width * ratio), height);

                g2d.setColor(Color.BLACK);
                g2d.drawRect(x - 25, y - 35, width, height);
        }

        private void selectTower(String type) {
                String tempId = "Temp";
                if (type.equals("Turret")) {
                        selectedTowerToBuild = new TurretTower(tempId);
                } else if (type.equals("Artillery")) {
                        selectedTowerToBuild = new ArtilleryTower(tempId);
                } else if (type.equals("Net")) {
                        selectedTowerToBuild = new NetThrowerTower(tempId);
                }
                
                showStatusMessage("SELECTED: " + type, Color.YELLOW);
        }

        private void handleMouseClick(int x, int y) {
                if (selectedTowerToBuild != null) {
                        if (!engine.isPositionValid(x, y)) {
                                showStatusMessage("INVALID AREA!", Color.RED);
                                return;
                        }

                        String id = selectedTowerToBuild.getClass().getSimpleName() + "-" + System.currentTimeMillis() % 10000;

                        Tower t = null;
                        if (selectedTowerToBuild instanceof TurretTower) {
                                t = new TurretTower(id);
                        } else if (selectedTowerToBuild instanceof ArtilleryTower) {
                                t = new ArtilleryTower(id);
                        } else if (selectedTowerToBuild instanceof NetThrowerTower) {
                                t = new NetThrowerTower(id);
                        }

                        t.setLocation(x, y);

                        if (engine.buildTower(t)) {
                                showStatusMessage("BUILT!", Color.GREEN);
                                selectedTowerToBuild = null;
                        } else {
                                showStatusMessage("NOT ENOUGH GOLD!", Color.RED);
                        }
                }
        }

        private JLabel createStyledLabel(String text, Color color, Font font) {
                JLabel lbl = new JLabel(text);
                lbl.setFont(font);
                lbl.setForeground(color);
                return lbl;
        }
}