package org.example;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class Main {

    // ✅ Smooth natural typing animation
    private static void smoothType(String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();

            if (c == ' ') {
                Thread.sleep(37); // faster for spaces
            } else {
                Thread.sleep(70); // smooth typing speed
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        String filePath = "D:\\projects\\lyrics_Song\\I Think They Call This Love-Downringtone.com.wav";
        File file = new File(filePath);

        String[] lyrics = {
                "All I dream of is your eyes",
                "All I long for is your touch",
                "And, darlin', something tells me, tells me it's enough ###",
                "You can say that I'm a fool",
                "And I don't know very much",
                "But I think they call-",
                "This love..."
        };

        int[] timing = { 0, 4, 7, 14, 17, 21, 24};

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            clip.start(); // start music
            System.out.println();
            System.out.println("I Think They Call This Love... Lyrics:");
            System.out.println();
            long start = System.currentTimeMillis();

            for (int i = 0; i < lyrics.length; i++) {
                long delay = timing[i] * 1000L;
                long now = System.currentTimeMillis();
                long wait = delay - (now - start);

                if (wait > 0) Thread.sleep(wait);

                smoothType(lyrics[i]); // ✅ smoother typing
            }

            while (clip.isRunning()) Thread.sleep(50);

            clip.close();

        } catch (UnsupportedAudioFileException | LineUnavailableException |
                 IOException | InterruptedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
