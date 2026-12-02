/** ConcreteCommands da luz. Cada record guarda o dispositivo que vai acionar. */
public final class LightCommands {
    private LightCommands() {}

    public record On(Light light) implements Command {
        public void execute() { light.on(); }
    }

    public record Off(Light light) implements Command {
        public void execute() { light.off(); }
    }
}
