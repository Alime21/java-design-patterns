public class SongIterator implements Iterator<String> {
    private String[] songs;
    private int size;
    private int position = 0;

    public SongIterator(String[] songs, int size) {
        this.songs = songs;
        this.size = size;
    }

    @Override
    public boolean hasNext() {
        return position < size && songs[position] != null;
    }

    @Override 
    public String next() {
        String song = songs[positon];
        position++;
        return song;
    }
}