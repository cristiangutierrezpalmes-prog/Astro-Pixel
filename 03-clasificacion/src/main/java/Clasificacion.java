/**
 * Clasificación de la recreativa de ASTRO PIXEL.
 */
public class Clasificacion {

    /**
     * TODO 1: con if, else if y else devuelve "ORO" si puntos es 1000 o más,
     * "PLATA" si es 500 o más, "BRONCE" si es mayor que 0 y "SIN MEDALLA" en otro caso.
     */
    static String medalla(int puntos) {
        return "";
    }

    /**
     * TODO 2: con una expresión switch devuelve "Orbita" para el nivel 1, "Asteroides" para el 2
     * y "Marte" para el 3. Para cualquier otro nivel, lanza
     * IllegalArgumentException con el mensaje "nivel no valido: " seguido del nivel.
     */
    static String nombreNivel(int nivel) {
        return "";
    }

    /**
     * TODO 3: con un bucle for clásico (con índice) devuelve la suma de todas las puntuaciones.
     */
    static int total(int[] puntuaciones) {
        return 0;
    }

    /**
     * TODO 4: con un bucle for-each devuelve la puntuación más alta. Si el array está vacío, devuelve 0.
     */
    static int mejor(int[] puntuaciones) {
        return 0;
    }

    /**
     * TODO 5: devuelve la posición de la primera puntuación mayor que limite.
     * Usa break para salir del bucle en cuanto la encuentres. Si no hay ninguna, devuelve -1.
     */
    static int primeraSobre(int[] puntuaciones, int limite) {
        return -1;
    }

    /**
     * TODO 6: convierte el texto en un número con Integer.parseInt. Si el texto no es
     * un número (NumberFormatException) o el número es negativo, devuelve 0.
     */
    static int leerPuntos(String texto) {
        return 0;
    }

    public static void main(String[] args) {
        int[] partidas = {450, 1200, 80, 730};
        for (int i = 0; i < partidas.length; i++) {
            System.out.println("Partida " + (i + 1) + ": " + partidas[i] + " " + medalla(partidas[i]));
        }
        System.out.println("Total: " + total(partidas) + " | Mejor: " + mejor(partidas));
        System.out.println("Primera sobre 1000: posicion " + primeraSobre(partidas, 1000));
        System.out.println("Nivel 3: " + nombreNivel(3));
        System.out.println("Puntos leidos: " + leerPuntos("250") + " y " + leerPuntos("mucho"));
    }
}
