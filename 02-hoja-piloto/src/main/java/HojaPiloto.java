import java.util.Scanner;

/**
 * Hoja de piloto de ASTRO PIXEL: calcula los puntos, la medalla y el combustible.
 */
public class HojaPiloto {

    // TODO 1: declara la constante PUNTOS_POR_ENEMIGO (static final int) con el valor 50.

    /**
     * TODO 2: devuelve enemigos * PUNTOS_POR_ENEMIGO + bonus.
     */
    static int calcularPuntos(int enemigos, int bonus) {
        return 0;
    }

    /**
     * TODO 3: devuelve los litros sin decimales con una conversión explícita. 75.9 da 75.
     */
    static int litrosEnteros(double combustible) {
        return 0;
    }

    /**
     * TODO 4: devuelve "ORO" si puntos es 300 o más, "PLATA" si es 150 o más
     * y "BRONCE" en otro caso. Usa el operador ternario.
     */
    static String medalla(int puntos) {
        return "";
    }

    /**
     * TODO 5: quita los espacios de los extremos y pon en mayúscula la primera letra.
     * "  rayo " da "Rayo".
     */
    static String formatearNombre(String escrito) {
        return escrito;
    }

    /**
     * TODO 6: con un Scanner, lee el nombre, los enemigos derribados y el combustible
     * (cada dato con nextLine() y conviértelo con Integer.parseInt o Double.parseDouble).
     * Después muestra una línea como esta, sin bonus:
     * Piloto: Rayo | Puntos: 150 | Medalla: PLATA | Combustible: 75 litros
     */
    public static void main(String[] args) {
    }
}
