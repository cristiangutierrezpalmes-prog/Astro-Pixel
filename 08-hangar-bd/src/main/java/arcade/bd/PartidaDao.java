package arcade.bd;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Operaciones con las partidas guardadas. Ya está hecho: no lo cambies.
 */
public interface PartidaDao {

    Partida guardar(int pilotoId, int puntos, String zona) throws SQLException;

    Optional<Partida> buscar(int id) throws SQLException;

    List<Partida> listarPorZona(String zona) throws SQLException;

    boolean actualizarPuntos(int id, int puntos) throws SQLException;

    boolean borrar(int id) throws SQLException;

    int totalDePiloto(String nombre) throws SQLException;
}
