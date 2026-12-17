public class Client {
    public static void main(String[] args) {
        Projector projector = new Projector();
        SoundSystem soundSystem = new SoundSystem();
        MediaPlayer mediaPlayer = new MediaPlayer();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(projector, soundSystem, mediaPlayer);
        homeTheater.watchMovie();

        System.out.println("\n...After some time...\n");
        homeTheater.endMovie();
    }
}
