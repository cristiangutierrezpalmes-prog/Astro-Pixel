# Pantalla de arranque · ASTRO PÍXEL (lección 01)

Proyecto Maven con Java 21. La primera vez, Maven descarga JUnit.

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `src/main/java` | `MisionMarte.java`, tu programa (6 TODO) | Sí |
| `src/test/java` | `ComprobarArranque.java`, el comprobador (pruebas JUnit) | No |
| `pom.xml` | La configuración del proyecto | No |

1. Abre `src/main/java/MisionMarte.java` y completa los TODO de uno en uno.
2. Comprueba tu trabajo desde esta carpeta:

   ```text
   mvn test
   ```

   Verás una línea `[ OK ]` o `[FALLO]` por cada TODO y, al final, `PRUEBAS SUPERADAS: n / 6`.
   Mientras quede algún TODO en `[FALLO]`, Maven termina con `BUILD FAILURE`; con `6 / 6`, con `BUILD SUCCESS`.

3. Con `PRUEBAS SUPERADAS: 6 / 6`, compila, ejecuta y genera la documentación con las herramientas del JDK:

   ```text
   javac -d out src/main/java/MisionMarte.java
   java -cp out MisionMarte
   javadoc -author -d doc src/main/java/MisionMarte.java
   ```

   Con Maven, el mismo programa se ejecuta con `mvn -q compile exec:java`.
