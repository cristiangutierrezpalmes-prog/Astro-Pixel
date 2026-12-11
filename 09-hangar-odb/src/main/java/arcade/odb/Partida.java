package arcade.odb;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Partida jugada por un piloto: el lado «muchos» de la relación.
 */
@Entity
public class Partida {

    @Id
    @GeneratedValue
    private long id;

    @ManyToOne
    private Piloto piloto;

    private int puntos;
    private String zona;

    protected Partida() {
    }

    Partida(Piloto piloto, int puntos, String zona) {
        this.piloto = piloto;
        this.puntos = puntos;
        this.zona = zona;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    public int getPuntos() {
        return puntos;
    }

    public String getZona() {
        return zona;
    }
}
