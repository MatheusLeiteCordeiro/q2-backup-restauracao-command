/** ConcreteCommands do ventilador. getSpeed() não vira comando: só consulta o estado. */
public final class CeilingFanCommands {
    private CeilingFanCommands() {}

    public record High(CeilingFan fan) implements Command {
        public void execute() { fan.high(); }
    }

    public record Medium(CeilingFan fan) implements Command {
        public void execute() { fan.medium(); }
    }

    public record Low(CeilingFan fan) implements Command {
        public void execute() { fan.low(); }
    }

    public record Off(CeilingFan fan) implements Command {
        public void execute() { fan.off(); }
    }
}
