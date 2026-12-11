package arcade.bd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * PartidaDao con JDBC y SQLite.
 */
public class JdbcPartidaDao implements PartidaDao {

    private final Connection con;

    public JdbcPartidaDao(Connection con) {
        this.con = con;
    }

    /**
     * TODO 1: Inserta la partida con un PreparedStatement y devuélvela con el id generado (getGeneratedKeys).
     */
    @Override
    public Partida guardar(int pilotoId, int puntos, String zona) throws SQLException {
        throw new UnsupportedOperationException("TODO 1");
    }

    /**
     * TODO 2: Busca la partida por su id. Devuelve Optional.empty() si no existe.
     */
    @Override
    public Optional<Partida> buscar(int id) throws SQLException {
        throw new UnsupportedOperationException("TODO 2");
    }

    /**
     * TODO 3: Devuelve las partidas de la zona ordenadas de más a menos puntos.
     */
    @Override
    public List<Partida> listarPorZona(String zona) throws SQLException {
        throw new UnsupportedOperationException("TODO 3");
    }

    /**
     * TODO 4: Cambia los puntos. Devuelve true si se ha modificado una fila.
     */
    @Override
    public boolean actualizarPuntos(int id, int puntos) throws SQLException {
        throw new UnsupportedOperationException("TODO 4");
    }

    /**
     * TODO 5: Borra la partida. Devuelve true si se ha borrado una fila.
     */
    @Override
    public boolean borrar(int id) throws SQLException {
        throw new UnsupportedOperationException("TODO 5");
    }

    /**
     * TODO 6: Suma los puntos de las partidas del piloto con ese nombre (JOIN con piloto). Si no tiene, 0.
     */
    @Override
    public int totalDePiloto(String nombre) throws SQLException {
        throw new UnsupportedOperationException("TODO 6");
    }

    private static Partida leer(ResultSet rs) throws SQLException {
        return new Partida(rs.getInt("id"), rs.getInt("piloto_id"), rs.getInt("puntos"), rs.getString("zona"));
    }
}
