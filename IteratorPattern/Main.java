public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.addSong("Song 1");
        playlist.addSong("Song 2");

        Iterator<String> iterator = playlist.createIteator();

        system.out.println("Songs in the playlist:");
        while (iterator.hasNext()) {
            String song = iterator.next();
            system.out.println(song);
    }
}