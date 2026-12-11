package arcade.modelo;

import java.util.Objects;

/**
 * Arma que puede llevar una nave. Esta clase ya está terminada: úsala como modelo.
 */
public class Arma {
    private final String nombre;
    private final int impacto;

    /**
     * Crea un arma.
     *
     * @param nombre nombre del arma, por ejemplo "LASER"
     * @param impacto daño que hace cada disparo; debe ser positivo
     * @throws IllegalArgumentException si el impacto no es positivo
     * @throws NullPointerException si el nombre es null
     */
    public Arma(String nombre, int impacto) {
        if (impacto <= 0) {
            throw new IllegalArgumentException("el impacto debe ser positivo");
        }
        this.nombre = Objects.requireNonNull(nombre, "el arma necesita un nombre");
        this.impacto = impacto;
    }

    /**
     * Devuelve el nombre del arma.
     *
     * @return el nombre del arma
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el daño de cada disparo.
     *
     * @return el daño de cada disparo
     */
    public int getImpacto() {
        return impacto;
    }

    /**
     * Devuelve nombre e impacto, por ejemplo "LASER (10 de impacto)".
     *
     * @return nombre e impacto, por ejemplo "LASER (10 de impacto)"
     */
    @Override
    public String toString() {
        return nombre + " (" + impacto + " de impacto)";
    }

    /**
     * Dos armas son iguales si tienen el mismo nombre y el mismo impacto.
     *
     * @param otro objeto con el que se compara
     * @return true si es un arma con los mismos datos
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Arma arma)) {
            return false;
        }
        return impacto == arma.impacto && nombre.equals(arma.nombre);
    }

    /**
     * Devuelve código hash coherente con equals.
     *
     * @return código hash coherente con equals
     */
    @Override
    public int hashCode() {
        return Objects.hash(nombre, impacto);
    }
}