public class Playlist {
    private String[] songs;
    private int index = 0; 

    public Playlist(int capacity) {
        songs = new String[capacity]; 
    }

    public void addSong(String song) {
        if (index < songs.length) {
            songs[index++] = song;
        } else {
            System.out.println("Playlist is full. Cannot add more songs.");
        }
    }

    public Iterator<String> createIterator() {
        return new SongIterator(songs, index);
    }
}