# Base de datos del hangar · ASTRO PÍXEL (lección 08)

Proyecto Maven con Java 21. La primera vez, Maven descarga JUnit y el driver `sqlite-jdbc`.

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `src/main/java` | `arcade/bd`: `JdbcPartidaDao.java` (6 TODO), el resto de clases ya terminadas | Sí |
| `src/test/java` | `ComprobarHangarBd.java`, el comprobador (pruebas JUnit) | No |
| `pom.xml` | La configuración del proyecto | No |

1. Abre `src/main/java/arcade/bd/JdbcPartidaDao.java` y completa los TODO de uno en uno.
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

Se crea el fichero `arcade.db` en esta carpeta. Puedes abrirlo con DB Browser for SQLite.
