package arcade.odb;

import jakarta.persistence.EntityManagerFactory;

/**
 * Cliente de la práctica: guarda pilotos con sus partidas y los consulta.
 */
public class MisionMarte {
    public static void main(String[] args) {
        EntityManagerFactory emf = Odb.abrir(true);
        try {
            HangarDao dao = new HangarDao(emf);
            Piloto astra = new Piloto("Astra", 4);
            astra.anadirPartida(800, "Europa");
            astra.anadirPartida(950, "Marte");
            dao.guardar(astra);
            System.out.println("Guardado: " + dao.buscar("Astra").map(Piloto::toString).orElse("-"));
            System.out.println("En Marte: " + dao.pilotosDeZona("Marte"));
            System.out.println("Puntos de Astra: " + dao.totalPuntos("Astra"));
            dao.actualizarVidas("Astra", 6);
            System.out.println("Tras actualizar: " + dao.buscar("Astra").map(Piloto::toString).orElse("-"));
        } finally {
            emf.close();
        }
    }
}
