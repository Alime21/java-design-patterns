public class HomeTheaterFacade {
    private TheaterLights lights;
    private Projector projector;
    private SoundSystem soundSystem;
    private StreamingPlayer player;

    public HomeTheaterFacade(TheaterLights lights, Projector projector, SoundSystem soundSystem, StreamingPlayer player) {
        this.lights = lights;
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.player = player;
    }

    public void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        lights.dim(10);
        projector.on();
        projector.wideScreenMode();
        soundSystem.on();
        soundSystem.setSurroundSound();
        soundSystem.setVolume(20);
        player.on();
        player.play(movie);
    }

    public void endMovie() {
        System.out.println("Shutting down the home theater...");
        player.stop();
        player.off();
        soundSystem.off();
        projector.off();
        lights.on();
    }
}