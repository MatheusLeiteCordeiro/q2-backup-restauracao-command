/** ConcreteCommands da TV. */
public final class TVCommands {
    private TVCommands() {}

    public record On(TV tv) implements Command {
        public void execute() { tv.on(); }
    }

    public record Off(TV tv) implements Command {
        public void execute() { tv.off(); }
    }

    /** Guarda o canal no próprio comando para poder repeti-lo depois. */
    public record SetInputChannel(TV tv, int channel) implements Command {
        public void execute() { tv.setInputChannel(channel); }
    }

    /** Guarda o volume no próprio comando para poder repeti-lo depois. */
    public record SetVolume(TV tv, int volume) implements Command {
        public void execute() { tv.setVolume(volume); }
    }
}
