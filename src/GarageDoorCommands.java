/** ConcreteCommands do portão da garagem. */
public final class GarageDoorCommands {
    private GarageDoorCommands() {}

    public record Up(GarageDoor door) implements Command {
        public void execute() { door.up(); }
    }

    public record Down(GarageDoor door) implements Command {
        public void execute() { door.down(); }
    }

    public record Stop(GarageDoor door) implements Command {
        public void execute() { door.stop(); }
    }
}
