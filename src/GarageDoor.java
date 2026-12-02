import java.io.Serializable;

/** Receiver: portão da garagem. */
public class GarageDoor implements Serializable {
    public void up()   { System.out.println("Garagem: portao aberto"); }
    public void down() { System.out.println("Garagem: portao fechado"); }
    public void stop() { System.out.println("Garagem: portao parado"); }
}
