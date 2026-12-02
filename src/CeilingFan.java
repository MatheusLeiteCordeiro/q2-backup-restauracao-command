import java.io.Serializable;

/** Receiver: ventilador de teto com três velocidades. */
public class CeilingFan implements Serializable {
    public static final int OFF = 0, LOW = 1, MEDIUM = 2, HIGH = 3;

    private int speed = OFF;

    public void high()   { speed = HIGH;   System.out.println("Ventilador: velocidade alta"); }
    public void medium() { speed = MEDIUM; System.out.println("Ventilador: velocidade media"); }
    public void low()    { speed = LOW;    System.out.println("Ventilador: velocidade baixa"); }
    public void off()    { speed = OFF;    System.out.println("Ventilador: desligado"); }

    /** Só consulta o estado: por isso não tem comando correspondente. */
    public int getSpeed() { return speed; }
}
