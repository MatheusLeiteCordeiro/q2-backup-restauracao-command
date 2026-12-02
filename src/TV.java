import java.io.Serializable;

/** Receiver: televisão. */
public class TV implements Serializable {
    private int channel;
    private int volume;

    public void on()  { System.out.println("TV: ligada"); }
    public void off() { System.out.println("TV: desligada"); }

    public void setInputChannel(int channel) {
        this.channel = channel;
        System.out.println("TV: canal " + channel);
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("TV: volume " + volume);
    }
}
