import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public class Main {
    private static final String BORDER = "+------------------------------------------------------+";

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

        showHeader();
        System.out.println("                    SONG BOOK");
        System.out.println(BORDER);
        for (int i = 0; i < catalog.size(); i++) {
            Song song = catalog.get(i);
            System.out.printf(" %2d  %-34s  %s%n", i + 1, song.title, song.artist);
        }
        System.out.printf(" %2d  %-34s  %s%n", catalog.size() + 1,
                demoSong.title, demoSong.artist + " (original sound demo)");
        System.out.println(BORDER);
        System.out.print("Choose a song number (press Enter for the sound demo): ");

        int choice = catalog.size() + 1;
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();
                if (!input.isEmpty()) {
                    try {
                        choice = Integer.parseInt(input);
                    } catch (NumberFormatException ignored) {
                        choice = -1;
                    }
                }
            }
        }

        if (choice == catalog.size() + 1) {
            play(demoSong);
        } else if (choice >= 1 && choice <= catalog.size()) {
            Song selected = catalog.get(choice - 1);
            System.out.println("\nSelected: " + selected.title + " - " + selected.artist);
            System.out.println("This song is listed in the catalog; its licensed recording and lyrics are not included.");
        } else {
            System.out.println("Please choose a number from 1 to " + (catalog.size() + 1) + ".");
        }
    }

    private static void showHeader() {
        System.out.println(BORDER);
        System.out.println("|                  *** KARAOKE NIGHT ***                 |");
        System.out.println("|               Pick a song and sing along!              |");
        System.out.println(BORDER);
    }

    private static void play(Song song) throws InterruptedException {
        System.out.println("\n" + BORDER);
        System.out.println(" NOW SINGING: " + song.title);
        System.out.println(" ARTIST:      " + song.artist);
        System.out.println(" ORIGINAL SYNTH MELODY  |  LYRICS ON SCREEN");
        System.out.println(BORDER);

        boolean[] soundPlayed = {false};
        Thread music = new Thread(() -> {
            try {
                playOriginalMelody();
                soundPlayed[0] = true;
            } catch (Exception ignored) {
                // Audio output may not be available in the current environment.
            }
        }, "karaoke-demo-music");
        music.setDaemon(true);
        music.start();

        long startTime = System.currentTimeMillis();
        for (LyricLine line : song.lyrics) {
            long cueTime = startTime + line.seconds * 1000L;
            long waitTime = cueTime - System.currentTimeMillis();
            if (waitTime > 0) {
                Thread.sleep(waitTime);
            }
            System.out.printf("  [%s]  %s%n", formatTime(line.seconds), line.text);
        }

        music.join();
        System.out.println(BORDER);
        System.out.println(soundPlayed[0]
                ? "Demo finished! An original synthesized melody was played."
                : "Demo finished! Audio output is unavailable here; lyrics were displayed.");
        System.out.println("No commercial music or copyrighted lyrics are included.");
    }

    private static void playOriginalMelody() throws Exception {
        final float sampleRate = 44100f;
        AudioFormat format = new AudioFormat(sampleRate, 16, 1, true, false);
        SourceDataLine line = (SourceDataLine) AudioSystem.getLine(
                new javax.sound.sampled.DataLine.Info(SourceDataLine.class, format));
        line.open(format);
        line.start();

        // A short, original chiptune-style backing melody: 32 half-second notes.
        double[] notes = {
            392.00, 440.00, 523.25, 440.00, 392.00, 329.63, 349.23, 392.00,
            440.00, 523.25, 587.33, 523.25, 440.00, 392.00, 349.23, 329.63,
            392.00, 440.00, 523.25, 659.25, 587.33, 523.25, 440.00, 392.00,
            349.23, 392.00, 440.00, 523.25, 440.00, 392.00, 329.63, 261.63
        };
        int samplesPerNote = (int) (sampleRate * 0.5);
        byte[] audio = new byte[samplesPerNote * 2];

        try {
            for (double frequency : notes) {
                for (int i = 0; i < samplesPerNote; i++) {
                    double envelope = Math.min(1.0, Math.min(i / 500.0,
                            (samplesPerNote - i) / 1500.0));
                    short sample = (short) (Math.sin(2.0 * Math.PI * frequency * i / sampleRate)
                            * 5000 * Math.max(0, envelope));
                    audio[i * 2] = (byte) (sample & 0xff);
                    audio[i * 2 + 1] = (byte) ((sample >> 8) & 0xff);
                }
                line.write(audio, 0, audio.length);
            }
            line.drain();
        } finally {
            line.stop();
            line.close();
        }
    }

    private static String formatTime(int totalSeconds) {
        return String.format("%d:%02d", totalSeconds / 60, totalSeconds % 60);
    }
}
