import arcade.modelo.Arma;
import arcade.modelo.Nave;
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Comprobador de la práctica guiada. No lo modifiques.
 * Ejecútalo con mvn test desde la carpeta 04-hangar cada vez que termines un TODO.
 */
public class ComprobarHangar {
    private static int superadas = 0;
    private static int total = 0;

    @Test
    void comprobar() throws Exception {
        prueba("TODO 1 - El constructor rechaza 0 y 10 vidas", () ->
                lanza(IllegalArgumentException.class, () -> new Nave("Fantasma", 0, laser()))
                && lanza(IllegalArgumentException.class, () -> new Nave("Fantasma", 10, laser())));
        prueba("TODO 2 - vidasValidas acepta 1 y 9, rechaza 0 y 10", () ->
                Nave.vidasValidas(1) && Nave.vidasValidas(Nave.MAX_VIDAS)
                && !Nave.vidasValidas(0) && !Nave.vidasValidas(Nave.MAX_VIDAS + 1));
        prueba("TODO 3 - Las vidas nunca bajan de 0", () -> {
            Nave nave = new Nave("Rayo", 1, laser());
            nave.recibirImpacto();
            nave.recibirImpacto();
            return nave.getVidas() == 0;
        });
        prueba("TODO 4 - Sin vidas, isDestruida devuelve true", () -> {
            Nave nave = new Nave("Rayo", 1, laser());
            boolean antes = nave.isDestruida();
            nave.recibirImpacto();
            return !antes && nave.isDestruida();
        });
        prueba("TODO 5 - disparar delega en el arma y falla si la nave esta destruida", () -> {
            Nave nave = new Nave("Rayo", 1, laser());
            boolean texto = nave.disparar().equals("Rayo dispara: LASER (10 de impacto)");
            nave.recibirImpacto();
            return texto && lanza(IllegalStateException.class, nave::disparar);
        });
        prueba("TODO 6 - toString muestra nombre, vidas y arma", () ->
                new Nave("Rayo", 3, laser()).toString()
                        .equals("Rayo | vidas: 3 | arma: LASER (10 de impacto)"));

        System.out.println();
        System.out.println("PRUEBAS SUPERADAS: " + superadas + " / " + total);
        if (superadas == total) {
            System.out.println("NIVEL COMPLETADO. Ya puedes ejecutar el cliente.");
        }
        assertEquals(total, superadas, "Hay TODO en [FALLO]: lee qué TODO indica, corrígelo y vuelve a ejecutar mvn test.");
    }

    private static Arma laser() {
        return new Arma("LASER", 10);
    }

    private static boolean lanza(Class<? extends RuntimeException> tipo, Runnable accion) {
        try {
            accion.run();
            return false;
        } catch (RuntimeException e) {
            return tipo.isInstance(e);
        }
    }

    private static void prueba(String descripcion, BooleanSupplier prueba) {
        total++;
        boolean ok;
        try {
            ok = prueba.getAsBoolean();
        } catch (RuntimeException e) {
            ok = false;
        }
        if (ok) {
            superadas++;
        }
        System.out.println((ok ? "[ OK ]    " : "[FALLO]   ") + descripcion);
    }
}
