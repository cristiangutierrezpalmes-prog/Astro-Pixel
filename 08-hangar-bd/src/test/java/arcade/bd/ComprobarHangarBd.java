package arcade.bd;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Comprobador de la práctica guiada «Base de datos del hangar» (lección 08).
 * Se ejecuta con: mvn test
 */
class ComprobarHangarBd {


    private interface Comprobacion {
        boolean ejecutar() throws Exception;
    }

    /**
     * Prepara una base de datos de prueba y comprueba los 6 TODO.
     *
     * @throws SQLException si no se puede conectar
     */
    @Test
    void comprobar() throws Exception {
        try (Connection con = Bd.conectar()) {
            Bd.reiniciar(con, true);
            PartidaDao dao = new JdbcPartidaDao(con);
            int superadas = 0;
            superadas += prueba(1, "guardar devuelve el id generado", () -> {
                Partida p = dao.guardar(2, 300, "Europa");
                return p.id() == 5 && p.puntos() == 300 && p.zona().equals("Europa");
            });
            superadas += prueba(2, "buscar por id", () -> dao.buscar(2).map(Partida::puntos).orElse(-1) == 1430
                    && dao.buscar(99).isEmpty());
            superadas += prueba(3, "listarPorZona ordenado", () -> {
                List<Partida> luna = dao.listarPorZona("Luna");
                return luna.size() == 2 && luna.get(0).puntos() == 980 && luna.get(1).puntos() == 700;
            });
            superadas += prueba(4, "actualizarPuntos", () -> dao.actualizarPuntos(4, 750)
                    && dao.buscar(4).map(Partida::puntos).orElse(-1) == 750 && !dao.actualizarPuntos(99, 1));
            superadas += prueba(5, "borrar", () -> dao.borrar(5) && dao.buscar(5).isEmpty() && !dao.borrar(5));
            superadas += prueba(6, "totalDePiloto con JOIN", () -> dao.totalDePiloto("Rayo") == 2000
                    && dao.totalDePiloto("Fantasma") == 0);
            System.out.println();
            System.out.println("PRUEBAS SUPERADAS: " + superadas + " / 6");
            if (superadas == 6) {
                System.out.println("NIVEL COMPLETADO. Ya puedes ejecutar el cliente: mvn -q compile exec:java");
            }
            assertEquals(6, superadas, "Hay TODO en [FALLO]: lee qué TODO indica, corrígelo y vuelve a ejecutar mvn test.");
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
