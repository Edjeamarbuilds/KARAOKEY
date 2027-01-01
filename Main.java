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

    public static void main(String[] args) throws InterruptedException {
        List<Song> catalog = Arrays.asList(
            new Song("Anak", "Freddie Aguilar"),
            new Song("Bituing Walang Ningning", "Sharon Cuneta"),
            new Song("Pangako Sa 'Yo", "Rey Valera"),
            new Song("Kahit Maputi Na ang Buhok Ko", "Rey Valera"),
            new Song("Sana Maulit Muli", "Gary Valenciano"),
            new Song("Forevermore", "Side A"),
            new Song("Harana", "Parokya ni Edgar"),
            new Song("With a Smile", "Eraserheads"),
            new Song("Ang Huling El Bimbo", "Eraserheads"),
            new Song("Hinahanap-hanap Kita", "Rivermaya"),
            new Song("You'll Be Safe Here", "Rivermaya"),
            new Song("Huwag Na Huwag Mong Sasabihin", "Kitchie Nadal"),
            new Song("Narda", "Kamikazee"),
            new Song("Beer", "Itchyworms"),
            new Song("Halik", "Aegis"),
            new Song("Luha", "Aegis"),
            new Song("Basang Basa sa Ulan", "Aegis"),
            new Song("The Day You Said Goodnight", "Hale"),
            new Song("Tadhana", "Up Dharma Down"),
            new Song("Mundo", "IV of Spades"),
            new Song("My Way", "Frank Sinatra")
        );

        Song demoSong = new Song(
            "Midnight Lights",
            "Karaoke Demo",
            new LyricLine(0, "The city wakes beneath the silver sky"),
            new LyricLine(4, "A thousand windows shining bright"),
            new LyricLine(8, "We find our way, just you and I"),
            new LyricLine(12, "And sing into the night")
        );

        System.out.println("==============================");
        System.out.println("     KARAOKE SONG CATALOG    ");
        System.out.println("==============================");
        System.out.println("A starter list of popular karaoke favorites:");
        for (int i = 0; i < catalog.size(); i++) {
            Song song = catalog.get(i);
            System.out.printf("%2d. %-35s - %s%n", i + 1, song.title, song.artist);
        }

        System.out.println();
        System.out.println("Sample lyric display (original demo song):");
        System.out.println("Now singing: " + demoSong.title);
        System.out.println("Artist:      " + demoSong.artist);
        System.out.println("------------------------------");

        long startTime = System.currentTimeMillis();
        for (LyricLine line : demoSong.lyrics) {
            long cueTime = startTime + line.seconds * 1000L;
            long waitTime = cueTime - System.currentTimeMillis();
            if (waitTime > 0) {
                Thread.sleep(waitTime);
            }
            System.out.printf("[%s]  %s%n", formatTime(line.seconds), line.text);
        }

        System.out.println("------------------------------");
        System.out.println("Catalog titles are listed for reference; lyrics and audio are not included.");
        System.out.println("The sample lyrics are timed to appear live; audio playback is not included.");
    }

    private static String formatTime(int totalSeconds) {
        return String.format("%d:%02d", totalSeconds / 60, totalSeconds % 60);
    }
}
