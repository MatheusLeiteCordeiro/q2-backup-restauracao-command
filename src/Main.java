import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Client: monta os comandos e entrega ao controle remoto.
 *
 * Rode em dois processos para simular a pane elétrica:
 *   java -cp out Main configurar   (configura a casa e o programa "cai")
 *   java -cp out Main recuperar    (lê o histórico do disco e restaura a casa)
 */
public class Main {

    private static final Path HISTORICO = Path.of("historico.dat");

    public static void main(String[] args) throws IOException {
        String modo = args.length > 0 ? args[0] : "";
        switch (modo) {
            case "configurar" -> configurar();
            case "recuperar" -> recuperar();
            default -> System.out.println("Uso: java -cp out Main configurar | recuperar");
        }
    }

    private static void configurar() throws IOException {
        Files.deleteIfExists(HISTORICO);
        System.out.println("=== Configurando a casa ===");

        Light luz = new Light();
        CeilingFan ventilador = new CeilingFan();
        GarageDoor garagem = new GarageDoor();
        Hottub hidromassagem = new Hottub();
        SecurityControl alarme = new SecurityControl();
        Sound som = new Sound();
        TV tv = new TV();

        RemoteControl controle = new RemoteControl(HISTORICO);
        controle.executar(new LightCommands.On(luz));
        controle.executar(new CeilingFanCommands.Medium(ventilador));
        controle.executar(new GarageDoorCommands.Down(garagem));
        controle.executar(new HottubCommands.Circulate(hidromassagem));
        controle.executar(new HottubCommands.SetTemperature(hidromassagem, 38));
        controle.executar(new HottubCommands.JetsOn(hidromassagem));
        controle.executar(new SecurityControlCommands.Arm(alarme));
        controle.executar(new SoundCommands.On(som));
        controle.executar(new SoundCommands.SetRadio(som));
        controle.executar(new SoundCommands.SetVolume(som, 8));
        controle.executar(new TVCommands.On(tv));
        controle.executar(new TVCommands.SetInputChannel(tv, 3));
        controle.executar(new TVCommands.SetVolume(tv, 15));

        System.out.println();
        System.out.println("*** PANE ELETRICA! O programa caiu. ***");
        System.out.println("Historico salvo em " + HISTORICO);
    }

    private static void recuperar() {
        if (!Files.exists(HISTORICO)) {
            System.out.println("Nenhum historico encontrado. Rode 'configurar' antes.");
            return;
        }
        System.out.println("=== Energia de volta: restaurando a casa a partir do disco ===");
        RemoteControl controle = new RemoteControl(HISTORICO);
        controle.recuperar();
        System.out.println();
        System.out.println("Casa restaurada exatamente como antes da pane.");
    }
}
