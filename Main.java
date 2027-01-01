import java.util.Arrays;
import java.util.List;

public class Main {
    static class LyricLine {
        final int seconds;
        final String text;

        LyricLine(int seconds, String text) {
            this.seconds = seconds;
            this.text = text;
        }
    }

    static class Song {
        final String title;
        final String artist;
        final List<LyricLine> lyrics;

        Song(String title, String artist, LyricLine... lyrics) {
            this.title = title;
            this.artist = artist;
            this.lyrics = Arrays.asList(lyrics);
        }
    }

    public static void main(String[] args) {
        Song demoSong = new Song(
            "Midnight Lights",
            "Karaoke Demo",
            new LyricLine(0, "The city wakes beneath the silver sky"),
            new LyricLine(4, "A thousand windows shining bright"),
            new LyricLine(8, "We find our way, just you and I"),
            new LyricLine(12, "And sing into the night")
        );

        System.out.println("==============================");
        System.out.println("       JAVA KARAOKE DEMO      ");
        System.out.println("==============================");
        System.out.println("Now singing: " + demoSong.title);
        System.out.println("Artist:      " + demoSong.artist);
        System.out.println("------------------------------");

        for (LyricLine line : demoSong.lyrics) {
            System.out.printf("[%s]  %s%n", formatTime(line.seconds), line.text);
        }

        System.out.println("------------------------------");
        System.out.println("Demo finished! Choose a song and sing along.");
        System.out.println("Note: This sample displays lyrics; it does not play audio.");
    }

    private static String formatTime(int totalSeconds) {
        return String.format("%d:%02d", totalSeconds / 60, totalSeconds % 60);
    }
}
