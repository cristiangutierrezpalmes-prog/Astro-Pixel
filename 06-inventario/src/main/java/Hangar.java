import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;

/**
 * Inventario del hangar de ASTRO PIXEL.
 */
public class Hangar {

    /** Una partida registrada: piloto, zona y puntos. Ya está hecho: no lo cambies. */
    record Registro(String piloto, String zona, int puntos) { }

    /**
     * TODO 1: devuelve la suma de todas las casillas de la matriz (filas de distinto tamaño incluidas).
     */
    static int totalMatriz(int[][] mapa) {
        return 0;
    }

    /**
     * TODO 2: devuelve los nombres sin repetir y ordenados alfabéticamente.
     * Pista: un TreeSet y después new ArrayList<>(...).
     */
    static List<String> sinRepetidos(List<String> nombres) {
        return new ArrayList<>();
    }

    /**
     * TODO 3: devuelve un Map ordenado por zona (TreeMap) con la suma de puntos de cada zona.
     */
    static Map<String, Integer> puntosPorZona(List<Registro> registros) {
        return new TreeMap<>();
    }

    /**
     * TODO 4: con un Iterator, quita de la lista los registros con menos puntos que minimo
     * y devuelve cuántos ha quitado.
     */
    static int eliminarBajos(List<Registro> registros, int minimo) {
        return 0;
    }

    /**
     * TODO 5: con un stream, devuelve los nombres de los 3 registros con más puntos,
     * de mayor a menor.
     */
    static List<String> top3(List<Registro> registros) {
        return List.of();
    }

    /**
     * TODO 6: devuelve true si el código tiene dos letras mayúsculas, un guion y cuatro cifras,
     * como "AP-2027". Usa una expresión regular.
     */
    static boolean codigoValido(String codigo) {
        return false;
    }

    public static void main(String[] args) {
        int[][] mapa = {{0, 1, 0}, {2, 0}, {1, 1, 1, 0}};
        System.out.println("Enemigos en el mapa: " + totalMatriz(mapa));
        System.out.println("Pilotos: " + sinRepetidos(List.of("Rayo", "Nova", "Rayo", "Astra")));

        List<Registro> registros = new ArrayList<>(List.of(
                new Registro("Rayo", "Marte", 1250), new Registro("Nova", "Marte", 1430),
                new Registro("Cometa", "Luna", 980), new Registro("Astra", "Luna", 300),
                new Registro("Rayo", "Luna", 700)));
        System.out.println("Por zona: " + puntosPorZona(registros));
        System.out.println("Top 3: " + top3(registros));
        System.out.println("Quitados (menos de 500): " + eliminarBajos(registros, 500) + " | quedan " + registros.size());
        System.out.println("AP-2027: " + codigoValido("AP-2027") + " | ap-27: " + codigoValido("ap-27"));
    }
}
