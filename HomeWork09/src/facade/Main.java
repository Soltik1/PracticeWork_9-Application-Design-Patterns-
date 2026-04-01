package facade;

public class Main {
    public static void main(String[] args) {

        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.playGame();
        home.listenMusic();
        home.setVolume(5);
        home.shutdown();
    }
}