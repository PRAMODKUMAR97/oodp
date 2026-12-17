public class HomeTheaterFacade {
    private Projector projector;
    private SoundSystem soundSystem;
    private MediaPlayer mediaPlayer;

    public HomeTheaterFacade(Projector projector, SoundSystem soundSystem, MediaPlayer mediaPlayer) {
        this.projector = projector;
        this.soundSystem = soundSystem;
        this.mediaPlayer = mediaPlayer;
    }

    public void watchMovie() {
        System.out.println("Setting up the home theatre to watch a movie...");
        projector.on();
        soundSystem.on();
        mediaPlayer.play();
        System.out.println("Enjoy your movie!");
    }

    public void endMovie() {
        System.out.println("Shutting down the home theatre...");
        mediaPlayer.stop();
        soundSystem.off();
        projector.off();
        System.out.println("Goodbye!");
    }
}
