import java.io.Serializable;

/** Receiver: aparelho de som. */
public class Sound implements Serializable {
    private int volume;

    public void on()       { System.out.println("Som: ligado"); }
    public void off()      { System.out.println("Som: desligado"); }
    public void setCd()    { System.out.println("Som: entrada CD"); }
    public void setDvd()   { System.out.println("Som: entrada DVD"); }
    public void setRadio() { System.out.println("Som: entrada radio"); }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Som: volume " + volume);
    }
}
