import java.util.List;

/**
 * Flota de enemigos de ASTRO PIXEL: herencia, interfaces y polimorfismo.
 */
public class Flota {

    /** Algo que puede disparar. Ya está hecho: no lo cambies. */
    interface Disparable {
        int potencia();

        default String disparar() {
            return "dispara con potencia " + potencia();
        }
    }

    /** La superclase de todos los enemigos. Ya está hecha: no la cambies. */
    abstract static sealed class Enemigo permits Dron, Blindado, Jefe {
        private final String nombre;
        private int energia;

        protected Enemigo(String nombre, int energia) {
            if (energia <= 0) {
                throw new IllegalArgumentException("energia no valida: " + energia);
            }
            this.nombre = nombre;
            this.energia = energia;
        }

        String getNombre() {
            return nombre;
        }

        int getEnergia() {
            return energia;
        }

        boolean isDerrotado() {
            return energia == 0;
        }

        void recibirDisparo(int fuerza) {
            energia = Math.max(0, energia - fuerza);
        }

        abstract int puntos();
    }

    static final class Dron extends Enemigo {
        Dron(String nombre) {
            super(nombre, 20);
        }

        /** TODO 1: un dron da 50 puntos. */
        @Override
        int puntos() {
            return 0;
        }
    }

    static final class Blindado extends Enemigo {
        private final int blindaje;

        /**
         * TODO 2: si el blindaje es negativo, lanza IllegalArgumentException
         * con el mensaje "blindaje no valido: " seguido del blindaje. Si no, guárdalo.
         */
        Blindado(String nombre, int energia, int blindaje) {
            super(nombre, energia);
            this.blindaje = 0;
        }

        int getBlindaje() {
            return blindaje;
        }

        /**
         * TODO 3: el blindaje frena parte del disparo. Llama a super.recibirDisparo
         * con la fuerza menos el blindaje, sin bajar de 0.
         */
        @Override
        void recibirDisparo(int fuerza) {
            super.recibirDisparo(fuerza);
        }

        @Override
        int puntos() {
            return 120;
        }
    }

    /** TODO 4: un jefe da 500 puntos y dispara con potencia 30. */
    static final class Jefe extends Enemigo implements Disparable {
        Jefe(String nombre) {
            super(nombre, 100);
        }

        @Override
        int puntos() {
            return 0;
        }

        @Override
        public int potencia() {
            return 0;
        }
    }

    /**
     * TODO 5: devuelve la suma de los puntos de los enemigos derrotados.
     * Llama a puntos() sin preguntar de qué tipo es cada uno: polimorfismo.
     */
    static int puntosGanados(List<Enemigo> enemigos) {
        return 0;
    }

    /**
     * TODO 6: con un switch de patrones devuelve "Dron D-1", "Blindado T-9 con blindaje 5"
     * o "Jefe Coloso dispara con potencia 30" (usa disparar()).
     */
    static String describir(Enemigo e) {
        return "";
    }

    public static void main(String[] args) {
        List<Enemigo> flota = List.of(new Dron("D-1"), new Blindado("T-9", 40, 5), new Jefe("Coloso"));
        for (Enemigo e : flota) {
            System.out.println(describir(e));
        }
        for (Enemigo e : flota) {
            e.recibirDisparo(25);
            System.out.println(e.getNombre() + ": energia " + e.getEnergia());
        }
        System.out.println("Puntos ganados: " + puntosGanados(flota));
    }
}
