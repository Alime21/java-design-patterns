public class Main {
    public static void main(String[] args) {
        TheaterLights lights = new TheaterLights();
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();
        StreamingPlayer player = new StreamingPlayer();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(lights, projector, sound, player);

        homeTheater.watchMovie("Inception");
        System.out.println();
        homeTheater.endMovie();
    }
}