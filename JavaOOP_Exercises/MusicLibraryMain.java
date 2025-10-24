// 15. MusicLibrary example
import java.util.*;
class MusicLibrary {
    private List<String> songs = new ArrayList<>();
    public void addSong(String song) { songs.add(song); }
    public void removeSong(String song) { songs.remove(song); }
    public void playRandomSong() {
        if (!songs.isEmpty()) {
            String song = songs.get(new Random().nextInt(songs.size()));
            System.out.println("Playing: " + song);
        }
    }
}
public class MusicLibraryMain {
    public static void main(String[] args) {
        MusicLibrary ml = new MusicLibrary();
        ml.addSong("Song A");
        ml.addSong("Song B");
        ml.playRandomSong();
        ml.removeSong("Song A");
    }
}
