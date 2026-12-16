package arcade.modelo;

public class ArmaAsalto extends Arma {
    private static final int MAXIMO_ALCANCE = 1000;
    private static final int MINIMO_ALCANCE = 1;
    private int alcance;

    /**
     * Crea un arma de asalto:
     *
     * @param sNombre  String nombre del arma, por ejemplo "LÁSER"
     * @param iImpacto int impacto que hace cada disparo; debe ser positivo
     * @param iAlcande int alcance del arma de asalto
     * @throws java.lang.IllegalArgumentException si el impacto no es positivo
     * @throws java.lang.NullPointerException     si el nombre es null
     */

    public ArmaAsalto(String sNombre, int iImpacto, int iAlcande) {
        super(sNombre, iImpacto);
    }

    public void setAlcance(int iAlcance) {
        if (iAlcance > MAXIMO_ALCANCE || iAlcance < MINIMO_ALCANCE) {
            throw new IllegalStateException("Alcance no válido");
        }
        this.alcance = iAlcance;


    }
}