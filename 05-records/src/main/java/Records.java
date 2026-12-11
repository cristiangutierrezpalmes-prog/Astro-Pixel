import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Tabla de récords de ASTRO PIXEL guardada en ficheros.
 */
public class Records {

    /**
     * TODO 1: devuelve el nombre alineado a la izquierda en 8 caracteres, un espacio
     * y los puntos con 6 cifras. Usa String.format. Ejemplo: "Rayo     001250".
     */
    static String formatear(String nombre, int puntos) {
        return "";
    }

    /**
     * TODO 2: añade al final del fichero una línea "nombre;puntos".
     * Si el fichero no existe, se crea. Pista: Files.writeString con
     * StandardOpenOption.CREATE y StandardOpenOption.APPEND.
     */
    static void anadir(Path fichero, String nombre, int puntos) throws IOException {
    }

    /**
     * TODO 3: devuelve cuántas líneas tiene el fichero. Si no existe, devuelve 0.
     */
    static int contar(Path fichero) throws IOException {
        return 0;
    }

    /**
     * TODO 4: lee el fichero línea a línea con un BufferedReader y devuelve
     * la mejor puntuación ya formateada con formatear(). Si está vacío, devuelve "".
     */
    static String mejor(Path fichero) throws IOException {
        return "";
    }

    /**
     * TODO 5: guarda el array en binario con un DataOutputStream:
     * primero cuántos números hay y después cada número.
     */
    static void guardarBinario(Path fichero, int[] puntos) throws IOException {
    }

    /**
     * TODO 6: lee el fichero binario del TODO 5 y devuelve el array.
     */
    static int[] leerBinario(Path fichero) throws IOException {
        return new int[0];
    }

    public static void main(String[] args) throws IOException {
        Path texto = Path.of("records.txt");
        Files.deleteIfExists(texto);
        anadir(texto, "Rayo", 1250);
        anadir(texto, "Cometa", 980);
        anadir(texto, "Nova", 1430);
        System.out.println("Records guardados: " + contar(texto));
        System.out.println("Mejor: " + mejor(texto));

        Path binario = Path.of("puntos.dat");
        guardarBinario(binario, new int[] {1250, 980, 1430});
        int[] leidos = leerBinario(binario);
        System.out.println("Leidos del binario: " + leidos.length + " (" + Files.size(binario) + " bytes)");
    }
}
