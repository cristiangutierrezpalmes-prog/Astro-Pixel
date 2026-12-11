package arcade.odb;

import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Comprobador de la práctica guiada «Hangar de objetos» (lección 09).
 * Se ejecuta con: mvn test
 */
class ComprobarHangarOdb {


    private interface Comprobacion {
        boolean ejecutar() throws Exception;
    }

    /**
     * Crea una base de datos vacía y comprueba los 6 TODO.
     *
     */
    @Test
    void comprobar() throws Exception {
        EntityManagerFactory emf = Odb.abrir(true);
        try {
            HangarDao dao = new HangarDao(emf);
            int superadas = 0;
            superadas += prueba(1, "guardar con cascada", () -> {
                Piloto rayo = new Piloto("Rayo", 3);
                rayo.anadirPartida(1250, "Marte");
                rayo.anadirPartida(700, "Luna");
                Piloto nova = new Piloto("Nova", 5);
                nova.anadirPartida(1430, "Marte");
                dao.guardar(rayo);
                dao.guardar(nova);
                dao.guardar(new Piloto("Cometa", 2));
                return true;
            });
            superadas += prueba(2, "buscar por nombre", () -> dao.buscar("Nova").map(Piloto::getVidas).orElse(0) == 5
                    && dao.buscar("Fantasma").isEmpty());
            superadas += prueba(3, "pilotosDeZona con DISTINCT", () -> dao.pilotosDeZona("Marte").equals(List.of("Nova", "Rayo"))
                    && dao.pilotosDeZona("Europa").isEmpty());
            superadas += prueba(4, "actualizarVidas", () -> dao.actualizarVidas("Cometa", 4)
                    && dao.buscar("Cometa").map(Piloto::getVidas).orElse(0) == 4 && !dao.actualizarVidas("Fantasma", 4));
            superadas += prueba(5, "borrar en cascada", () -> {
                Piloto vega = new Piloto("Vega", 3);
                vega.anadirPartida(400, "Titan");
                dao.guardar(vega);
                return dao.borrar("Vega") && dao.buscar("Vega").isEmpty()
                        && dao.pilotosDeZona("Titan").isEmpty() && !dao.borrar("Vega");
            });
            superadas += prueba(6, "totalPuntos", () -> dao.totalPuntos("Rayo") == 1950 && dao.totalPuntos("Cometa") == 0);
            System.out.println();
            System.out.println("PRUEBAS SUPERADAS: " + superadas + " / 6");
            if (superadas == 6) {
                System.out.println("NIVEL COMPLETADO. Ya puedes ejecutar el cliente: mvn -q compile exec:java");
            }
            assertEquals(6, superadas, "Hay TODO en [FALLO]: lee qué TODO indica, corrígelo y vuelve a ejecutar mvn test.");
        } finally {
            emf.close();
        }
    }

    private static int prueba(int todo, String descripcion, Comprobacion c) {
        boolean ok;
        String detalle = "";
        try {
            ok = c.ejecutar();
        } catch (UnsupportedOperationException e) {
            ok = false;
            detalle = " (sin hacer)";
        } catch (Exception e) {
            ok = false;
            detalle = " (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")";
        }
        System.out.println((ok ? "[ OK ] " : "[FALLO] ") + "TODO " + todo + " - " + descripcion + detalle);
        return ok ? 1 : 0;
    }
}
