package arcade.odb;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.nio.file.Path;

/**
 * Abre la base de datos ObjectDB del hangar, en la carpeta desde la que se ejecuta el programa.
 */
public final class Odb {

    private static final Path FICHERO = Path.of("hangar.odb").toAbsolutePath();

    private Odb() {
    }

    /**
     * Abre (o crea) la base de datos.
     *
     * @param nueva true para borrar la base de datos anterior y empezar vacía
     * @return la factoría de EntityManager; ciérrala al terminar
     */
    public static EntityManagerFactory abrir(boolean nueva) {
        return Persistence.createEntityManagerFactory("objectdb:" + FICHERO + (nueva ? ";drop" : ""));
    }
}
