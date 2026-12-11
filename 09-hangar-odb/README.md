# Hangar de objetos · ASTRO PÍXEL (lección 09)

Proyecto Maven con Java 21. La primera vez, Maven descarga JUnit y ObjectDB (de su repositorio).

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `src/main/java` | `arcade/odb`: `HangarDao.java` (6 TODO), el resto de clases ya terminadas | Sí |
| `src/test/java` | `ComprobarHangarOdb.java`, el comprobador (pruebas JUnit) | No |
| `pom.xml` | La configuración del proyecto | No |

1. Abre `src/main/java/arcade/odb/HangarDao.java` y completa los TODO de uno en uno.
2. Comprueba tu trabajo desde esta carpeta:

   ```text
   mvn test
   ```

   Verás una línea `[ OK ]` o `[FALLO]` por cada TODO y, al final, `PRUEBAS SUPERADAS: n / 6`.
   Mientras quede algún TODO en `[FALLO]`, Maven termina con `BUILD FAILURE`; con `6 / 6`, con `BUILD SUCCESS`.

3. Con `PRUEBAS SUPERADAS: 6 / 6`, ejecuta el cliente:

   ```text
   mvn -q compile exec:java
   ```

Se crea el fichero `hangar.odb` en esta carpeta. Puedes abrirlo con el explorador de ObjectDB.
