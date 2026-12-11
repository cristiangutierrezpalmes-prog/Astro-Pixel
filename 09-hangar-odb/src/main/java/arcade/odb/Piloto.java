package arcade.odb;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/**
 * Piloto con sus partidas: una relación uno a muchos.
 */
@Entity
public class Piloto {

    @Id
    @GeneratedValue
    private long id;

    private String nombre;
    private int vidas;

    @OneToMany(mappedBy = "piloto", cascade = CascadeType.ALL)
    private List<Partida> partidas = new ArrayList<>();

    protected Piloto() {
    }

    public Piloto(String nombre, int vidas) {
        this.nombre = nombre;
        this.vidas = validarVidas(vidas);
    }

    private static int validarVidas(int vidas) {
        if (vidas < 1 || vidas > 9) {
            throw new IllegalArgumentException("vidas fuera de rango: " + vidas);
        }
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = validarVidas(vidas);
    }

    public void anadirPartida(int puntos, String zona) {
        partidas.add(new Partida(this, puntos, zona));
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidas() {
        return vidas;
    }

    public List<Partida> getPartidas() {
        return List.copyOf(partidas);
    }

    @Override
    public String toString() {
        return nombre + " (" + vidas + " vidas)";
    }
}
