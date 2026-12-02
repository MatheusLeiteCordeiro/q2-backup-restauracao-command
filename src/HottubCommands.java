/** ConcreteCommands da hidromassagem. */
public final class HottubCommands {
    private HottubCommands() {}

    public record Circulate(Hottub hottub) implements Command {
        public void execute() { hottub.circulate(); }
    }

    public record JetsOn(Hottub hottub) implements Command {
        public void execute() { hottub.jetsOn(); }
    }

    public record JetsOff(Hottub hottub) implements Command {
        public void execute() { hottub.jetsOff(); }
    }

    /** Guarda a temperatura no próprio comando para poder repeti-la depois. */
    public record SetTemperature(Hottub hottub, int temperature) implements Command {
        public void execute() { hottub.setTemperature(temperature); }
    }
}
