package arcade.bd;

/**
 * Una partida guardada en la base de datos.
 *
 * @param id       clave primaria
 * @param pilotoId id del piloto que la jugó
 * @param puntos   puntos conseguidos
 * @param zona     zona en la que se jugó
 */
public record Partida(int id, int pilotoId, int puntos, String zona) {
}
