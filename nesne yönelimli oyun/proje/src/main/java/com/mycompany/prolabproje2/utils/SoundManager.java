// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.utils;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class SoundManager {

        private static SoundManager instance;
        private Clip backgroundMusic;
        private String currentMusicName = "";

        private SoundManager() {
        }

        public static SoundManager getInstance() {
                if (instance == null) {
                        instance = new SoundManager();
                }
                return instance;
        }

        public void playBackgroundMusic(String fileName) {
                if (currentMusicName.equals(fileName) && backgroundMusic != null && backgroundMusic.isRunning()) {
                        return;
                }

                try {
                        stopBackgroundMusic();

                        File soundFile = new File("assets/sounds/" + fileName);
                        if (soundFile.exists()) {
                                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                                backgroundMusic = AudioSystem.getClip();
                                backgroundMusic.open(audioIn);
                                backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);
                                backgroundMusic.start();
                                currentMusicName = fileName;
                        } else {
                                System.err.println("File not found: " + fileName);
                        }
                } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                        e.printStackTrace();
                }
        }

        public void playSound(String fileName) {
                try {
                        File soundFile = new File("assets/sounds/" + fileName);
                        if (soundFile.exists()) {
                                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
                                Clip clip = AudioSystem.getClip();
                                clip.open(audioIn);
                                clip.start();
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

        public void stopBackgroundMusic() {
                if (backgroundMusic != null) {
                        backgroundMusic.stop();
                        backgroundMusic.close();
                        currentMusicName = "";
                }
        }
}