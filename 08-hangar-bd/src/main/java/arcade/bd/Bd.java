package arcade.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Conexión con la base de datos SQLite del hangar.
 */
public final class Bd {

    private static final String URL = "jdbc:sqlite:arcade.db";

    private Bd() {
    }

    /**
     * Abre una conexión con la base de datos y activa las claves ajenas.
     *
     * @return una conexión abierta; ciérrala con try-with-resources
     * @throws SQLException si no se puede conectar
     */
    public static Connection conectar() throws SQLException {
        Connection con = DriverManager.getConnection(URL);
        try (Statement st = con.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }
        return con;
    }

    /**
     * Crea las tablas si no existen.
     *
     * @param con conexión abierta
     * @throws SQLException si falla el SQL
     */
    public static void crearTablas(Connection con) throws SQLException {
        try (Statement st = con.createStatement()) {
            st.execute("""
                    CREATE TABLE IF NOT EXISTS piloto (
                        id     INTEGER PRIMARY KEY AUTOINCREMENT,
                        nombre TEXT    NOT NULL UNIQUE,
                        vidas  INTEGER NOT NULL CHECK (vidas BETWEEN 1 AND 9)
                    )""");
            st.execute("""
                    CREATE TABLE IF NOT EXISTS partida (
                        id        INTEGER PRIMARY KEY AUTOINCREMENT,
                        piloto_id INTEGER NOT NULL REFERENCES piloto(id),
                        puntos    INTEGER NOT NULL CHECK (puntos >= 0),
                        zona      TEXT    NOT NULL
                    )""");
        }
    }

    /**
     * Borra las tablas y las vuelve a crear. Con datos, añade los pilotos y las partidas de ejemplo.
     *
     * @param con   conexión abierta
     * @param datos true para cargar los datos de ejemplo
     * @throws SQLException si falla el SQL
     */
    public static void reiniciar(Connection con, boolean datos) throws SQLException {
        try (Statement st = con.createStatement()) {
            st.execute("DROP TABLE IF EXISTS partida");
            st.execute("DROP TABLE IF EXISTS piloto");
            st.execute("DELETE FROM sqlite_sequence");
        } catch (SQLException e) {
            // sqlite_sequence aún no existe la primera vez: no pasa nada
        }
        crearTablas(con);
        if (datos) {
            try (Statement st = con.createStatement()) {
                st.executeUpdate("INSERT INTO piloto (nombre, vidas) VALUES ('Rayo', 3), ('Nova', 5), ('Cometa', 2)");
                st.executeUpdate("INSERT INTO partida (piloto_id, puntos, zona) VALUES "
                        + "(1, 1250, 'Marte'), (2, 1430, 'Marte'), (3, 980, 'Luna'), (1, 700, 'Luna')");
            }
        }
    }
}
