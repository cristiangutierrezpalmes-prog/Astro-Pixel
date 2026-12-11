# Tabla de récords · ASTRO PÍXEL (lección 05)

Proyecto Maven con Java 21. La primera vez, Maven descarga JUnit.

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `src/main/java` | `Records.java`, tu programa (6 TODO) | Sí |
| `src/test/java` | `ComprobarRecords.java`, el comprobador (pruebas JUnit) | No |
| `pom.xml` | La configuración del proyecto | No |

1. Abre `src/main/java/Records.java` y completa los TODO de uno en uno.
2. Comprueba tu trabajo desde esta carpeta:

   ```text
   mvn test
   ```

   Verás una línea `[ OK ]` o `[FALLO]` por cada TODO y, al final, `PRUEBAS SUPERADAS: n / 6`.
   Mientras quede algún TODO en `[FALLO]`, Maven termina con `BUILD FAILURE`; con `6 / 6`, con `BUILD SUCCESS`.

3. Con `PRUEBAS SUPERADAS: 6 / 6`, ejecuta el programa. Creará `records.txt` y `puntos.dat` en esta carpeta:

   ```text
   mvn -q compile exec:java
   ```
