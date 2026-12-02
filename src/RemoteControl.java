import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Invoker: o controle remoto universal. Só conhece a interface Command,
 * nunca as classes dos dispositivos.
 */
public class RemoteControl {

    private final Path arquivo;

    /** Comandos executados, na ordem em que aconteceram. */
    private final List<Command> historico = new ArrayList<>();

    public RemoteControl(Path arquivo) {
        this.arquivo = arquivo;
    }

    public void executar(Command comando) {
        comando.execute();
        // Registra só depois de executar: uma ação que falhou não entra no histórico.
        historico.add(comando);
        // Grava a cada comando: a pane pode acontecer a qualquer momento.
        salvarHistorico();
    }

    /**
     * Grava o histórico inteiro, sempre no MESMO stream: assim comandos que
     * apontam para o mesmo dispositivo continuam apontando para o mesmo
     * objeto depois do load(). Reescrever o arquivo também evita o problema
     * de fazer append em ObjectOutputStream (cabeçalho duplicado).
     */
    private void salvarHistorico() {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo))) {
            out.writeInt(historico.size());
            for (Command comando : historico) {
                comando.store(out);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Nao foi possivel gravar " + arquivo, e);
        }
    }

    /** Depois da pane: carrega os comandos do disco e reexecuta na ordem gravada. */
    public void recuperar() {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            int quantidade = in.readInt();
            for (int i = 0; i < quantidade; i++) {
                Command comando = Command.load(in);
                comando.execute();
                historico.add(comando);
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Nao foi possivel recuperar " + arquivo, e);
        }
    }
}
