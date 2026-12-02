import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Command: toda ação da casa vira um objeto com execute().
 * Para backup e restauração, o comando também sabe se gravar (store)
 * e ser lido de volta (load) do disco.
 */
public interface Command extends Serializable {

    void execute();

    /** Grava este comando (com o dispositivo e os parâmetros dele) no arquivo. */
    default void store(ObjectOutputStream out) throws IOException {
        out.writeObject(this);
    }

    /** Lê do arquivo o próximo comando gravado. */
    static Command load(ObjectInputStream in) throws IOException, ClassNotFoundException {
        return (Command) in.readObject();
    }
}
