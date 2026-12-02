import java.util.ArrayList;
import java.util.List;

/**
 * Invoker: o controle remoto universal. Só conhece a interface Command,
 * nunca as classes dos dispositivos.
 */
public class RemoteControl {

    /** Comandos executados, na ordem em que aconteceram. */
    private final List<Command> historico = new ArrayList<>();

    public void executar(Command comando) {
        comando.execute();
        // Registra só depois de executar: uma ação que falhou não entra no histórico.
        historico.add(comando);
    }
}
