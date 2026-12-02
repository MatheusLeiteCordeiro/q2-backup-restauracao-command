/** ConcreteCommands do aparelho de som. */
public final class SoundCommands {
    private SoundCommands() {}

    public record On(Sound sound) implements Command {
        public void execute() { sound.on(); }
    }

    public record Off(Sound sound) implements Command {
        public void execute() { sound.off(); }
    }

    public record SetCd(Sound sound) implements Command {
        public void execute() { sound.setCd(); }
    }

    public record SetDvd(Sound sound) implements Command {
        public void execute() { sound.setDvd(); }
    }

    public record SetRadio(Sound sound) implements Command {
        public void execute() { sound.setRadio(); }
    }

    /** Guarda o volume no próprio comando para poder repeti-lo depois. */
    public record SetVolume(Sound sound, int volume) implements Command {
        public void execute() { sound.setVolume(volume); }
    }
}
