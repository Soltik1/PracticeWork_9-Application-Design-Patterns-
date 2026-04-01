package facade;

public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    // 🎬 Смотреть фильм
    public void watchMovie() {
        System.out.println("\nЗапуск фильма...");
        tv.on();
        audio.on();
        audio.setVolume(15);
        dvd.play();
    }

    // 🎮 Играть
    public void playGame() {
        System.out.println("\nЗапуск игры...");
        tv.on();
        console.on();
        console.startGame();
    }

    // 🎵 Слушать музыку
    public void listenMusic() {
        System.out.println("\nВключение музыки...");
        tv.on();
        audio.on();
        audio.setVolume(20);
    }

    // 🔊 Регулировка громкости
    public void setVolume(int volume) {
        audio.setVolume(volume);
    }

    // ❌ Выключить всё
    public void shutdown() {
        System.out.println("\nВыключение системы...");
        tv.off();
        audio.off();
        dvd.stop();
    }
}