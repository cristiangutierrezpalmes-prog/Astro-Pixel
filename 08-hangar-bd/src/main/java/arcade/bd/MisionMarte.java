package arcade.bd;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Cliente de la práctica: usa el DAO para mostrar y cambiar partidas.
 */
public class MisionMarte {
    public static void main(String[] args) {
        try (Connection con = Bd.conectar()) {
            Bd.reiniciar(con, true);
            PartidaDao dao = new JdbcPartidaDao(con);
            dao.guardar(3, 1100, "Marte");
            System.out.println("Marte:");
            for (Partida p : dao.listarPorZona("Marte")) {
                System.out.println("  partida " + p.id() + ": " + p.puntos());
            }
            System.out.println("Total de Rayo: " + dao.totalDePiloto("Rayo"));
            dao.borrar(4);
            System.out.println("Total de Rayo tras borrar su peor partida: " + dao.totalDePiloto("Rayo"));
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}
