# Hoja de piloto · ASTRO PÍXEL (lección 02)

Proyecto Maven con Java 21. La primera vez, Maven descarga JUnit.

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `src/main/java` | `HojaPiloto.java`, tu programa (6 TODO) | Sí |
| `src/test/java` | `ComprobarHoja.java`, el comprobador (pruebas JUnit) | No |
| `pom.xml` | La configuración del proyecto | No |

1. Abre `src/main/java/HojaPiloto.java` y completa los TODO de uno en uno.
2. Comprueba tu trabajo desde esta carpeta:

   ```text
   mvn test
   ```

   Verás una línea `[ OK ]` o `[FALLO]` por cada TODO y, al final, `PRUEBAS SUPERADAS: n / 6`.
   Mientras quede algún TODO en `[FALLO]`, Maven termina con `BUILD FAILURE`; con `6 / 6`, con `BUILD SUCCESS`.

3. Con `PRUEBAS SUPERADAS: 6 / 6`, ejecuta tu programa y escribe los datos:

   ```text
   mvn -q compile exec:java
   ```
