package facade;

public class TV {
    public void on() {
        System.out.println("TV включен");
    }

    public void off() {
        System.out.println("TV выключен");
    }

    public void setChannel(int channel) {
        System.out.println("Переключение на канал " + channel);
    }
}