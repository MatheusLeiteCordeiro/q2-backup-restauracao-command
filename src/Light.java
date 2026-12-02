import java.io.Serializable;

/** Receiver: a luz da casa. */
public class Light implements Serializable {
    public void on()  { System.out.println("Luz: ligada"); }
    public void off() { System.out.println("Luz: desligada"); }
}
