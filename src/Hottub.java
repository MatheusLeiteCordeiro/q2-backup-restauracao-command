import java.io.Serializable;

/** Receiver: banheira de hidromassagem. */
public class Hottub implements Serializable {
    private int temperature;

    public void circulate() { System.out.println("Hidromassagem: circulando a agua"); }
    public void jetsOn()    { System.out.println("Hidromassagem: jatos ligados"); }
    public void jetsOff()   { System.out.println("Hidromassagem: jatos desligados"); }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Hidromassagem: temperatura em " + temperature + " graus");
    }
}
