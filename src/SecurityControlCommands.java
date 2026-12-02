/** ConcreteCommands do alarme. */
public final class SecurityControlCommands {
    private SecurityControlCommands() {}

    public record Arm(SecurityControl alarm) implements Command {
        public void execute() { alarm.arm(); }
    }

    public record Disarm(SecurityControl alarm) implements Command {
        public void execute() { alarm.disarm(); }
    }
}
