package arcade.odb;

import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import java.util.Optional;

/**
 * Acceso a los pilotos y partidas del hangar guardados en ObjectDB.
 * Cada método abre su EntityManager y lo cierra al terminar.
 */
public class HangarDao {

    private final EntityManagerFactory emf;

    public HangarDao(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /**
     * TODO 1: Guarda el piloto (y, en cascada, sus partidas) dentro de una transacción.
     */
    public void guardar(Piloto piloto) {
        throw new UnsupportedOperationException("TODO 1");
    }

    /**
     * TODO 2: Busca el piloto por nombre con una consulta JPQL. Devuelve Optional.empty() si no existe.
     */
    public Optional<Piloto> buscar(String nombre) {
        throw new UnsupportedOperationException("TODO 2");
    }

    /**
     * TODO 3: Devuelve los nombres de los pilotos con partidas en esa zona, sin repetir y ordenados (SELECT DISTINCT ... ORDER BY).
     */
    public List<String> pilotosDeZona(String zona) {
        throw new UnsupportedOperationException("TODO 3");
    }

    /**
     * TODO 4: Cambia las vidas del piloto en una transacción. Devuelve false si no existe.
     */
    public boolean actualizarVidas(String nombre, int vidas) {
        throw new UnsupportedOperationException("TODO 4");
    }

    /**
     * TODO 5: Borra el piloto (y sus partidas, en cascada) en una transacción. Devuelve false si no existe.
     */
    public boolean borrar(String nombre) {
        throw new UnsupportedOperationException("TODO 5");
    }

    /**
     * TODO 6: Suma los puntos de las partidas del piloto. SUM devuelve null si no hay partidas: en ese caso, 0.
     */
    public long totalPuntos(String nombre) {
        throw new UnsupportedOperationException("TODO 6");
    }
}
