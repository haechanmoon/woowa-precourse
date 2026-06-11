package planetlotto.domain;

import java.io.InputStream;
import javazoom.jl.player.Player;

public class SoundPlayer {

    private static Player currentPlayer;

    public void Play(String filename) {
        stop(); // 이전 음악 정지
        new Thread(() -> {
            try (InputStream is = getClass().getClassLoader().getResourceAsStream(filename)) {
                if (is != null) {
                    Player player = new Player(is);
                    currentPlayer = player;
                    player.play();
                } else {
                    System.err.println("Sound file not found: " + filename);
                }
            } catch (Exception ex) {
                // Ignore exceptions during sound playback
            }
        }).start();
    }

    public static void stop() {
        if (currentPlayer != null) {
            currentPlayer.close();
            currentPlayer = null;
        }
    }

    public SoundPlayer() {
    }
}