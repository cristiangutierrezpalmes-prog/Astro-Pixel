package arcade.app;

import arcade.modelo.Arma;
import arcade.modelo.Nave;

public class MisionMarte {
    public static void main(String[] args) {
        Nave rayo = new Nave("Rayo", 3, new Arma("LASER", 10));
        System.out.println(rayo.disparar());

        rayo.recibirImpacto();
        System.out.println(rayo);

        rayo.cambiarArma(new Arma("MISIL puta pesadilla", 25));
        System.out.println(rayo.disparar());
    }
}
