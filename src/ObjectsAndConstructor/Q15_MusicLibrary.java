package ObjectsAndConstructor;
class MusicLibrary {
    String[] songs = new String[10];
    int count;
    void addSong(String value) {
        if (count < songs.length) songs[count++] = value;
        else System.out.println("Collection is full.");
    }
    void removeSong(String value) {
        for (int i = 0; i < count; i++) {
            if (songs[i].equals(value)) {
                for (int j = i; j < count - 1; j++) songs[j] = songs[j + 1];
                songs[--count] = null;
                return;
            }
        }
        System.out.println("Song not found.");
    }
    void playRandomSong() {
        if (count == 0) System.out.println("No songs available.");
        else {
            int index = (int)(Math.random() * count);
            System.out.println("Now playing: " + songs[index]);
        }
    }
}
public class Q15_MusicLibrary {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();
        library.addSong("Song A");
        library.addSong("Song B");
        library.addSong("Song C");
        library.playRandomSong();
        library.removeSong("Song B");
        library.playRandomSong();
    }
}
