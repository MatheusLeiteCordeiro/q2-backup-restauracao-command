import java.io.Serializable;

/** Receiver: alarme da casa. */
public class SecurityControl implements Serializable {
    public void arm()    { System.out.println("Alarme: ativado"); }
    public void disarm() { System.out.println("Alarme: desativado"); }
}
