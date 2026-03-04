// 230201029 Deniz Gündüz
// 220201050 Onur Bahadır

package com.mycompany.prolabproje2.utils;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class GameLogger {
        
        private static GameLogger instance;
        
        private static final String LOG_FILE = "savunma_gunlugu.txt";
        
        private GameLogger() {
                
        }
        
        public static GameLogger getInstance() {
                if (instance == null) {
                        instance = new GameLogger();
                }
                return instance;
        }
        
        public void log (String message) {
                System.out.println(message);
        
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE,true))) {
                        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
                        String timestamp = dtf.format(LocalDateTime.now());
                        
                        writer.write("[" + timestamp + "] " + message);
                        writer.newLine();
                } catch (IOException e) {
                        System.err.println("Log yazilamadi: " + e.getMessage());
                }
        }
        
        public void clearLog() {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE))) {
                        writer.write("--- SIMULASYON BASLADI (Logger) ----\n");
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }
}

