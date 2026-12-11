# ASTRO PÍXEL · Hangar de naves (lección 04)

Vas a construir la biblioteca `arcade-modelo` con las clases de la nave,
empaquetarla en un JAR y usarla desde otro módulo: `arcade-app`.

Es un proyecto Maven **multimódulo** con Java 21: el `pom.xml` de esta carpeta
es el padre y reúne tres módulos. La primera vez, Maven descarga JUnit.

## Qué hay en esta carpeta

| Carpeta | Qué contiene | ¿La modificas? |
|---|---|---|
| `arcade-modelo` | La biblioteca: `Arma.java` (terminada: úsala como modelo) y `Nave.java` (con 6 TODO), en `src/main/java/arcade/modelo` | Sí, solo `Nave.java` |
| `arcade-app` | `MisionMarte.java`, el programa que usa la biblioteca | No |
| `comprobar` | `ComprobarHangar.java`, las pruebas JUnit que revisan tus TODO | No |
| `pom.xml` | El proyecto padre, con la lista de módulos | No |

## Pasos

Trabaja desde la carpeta `04-hangar` en una terminal.

### 1. Completa un TODO de `Nave.java`

Hazlos de uno en uno, en orden.

### 2. Ejecuta el comprobador

```
mvn test
```

Maven compila los módulos en orden (primero `arcade-modelo`, después los que lo usan)
y ejecuta el comprobador. Verás una línea `[ OK ]` o `[FALLO]` por cada TODO y, al final,
`PRUEBAS SUPERADAS: n / 6`. Mientras quede algún TODO en `[FALLO]`, Maven termina con `BUILD FAILURE`.

Repite los pasos 1 y 2 hasta ver `PRUEBAS SUPERADAS: 6 / 6` y `BUILD SUCCESS`.

### 3. Empaqueta la biblioteca y el cliente

```
mvn -q package
```

Maven crea los JAR: `arcade-modelo/target/arcade-modelo-1.0.jar` (la biblioteca: el «cartucho»
con tus clases) y `arcade-app/target/arcade-app-1.0.jar`.

### 4. Ejecuta el cliente con los dos JAR en el classpath

Linux y macOS:

```
java -cp arcade-modelo/target/arcade-modelo-1.0.jar:arcade-app/target/arcade-app-1.0.jar arcade.app.MisionMarte
```

Windows (cambia `:` por `;`):

```
java -cp "arcade-modelo/target/arcade-modelo-1.0.jar;arcade-app/target/arcade-app-1.0.jar" arcade.app.MisionMarte
```

Resultado esperado:

```
Rayo dispara: LASER (10 de impacto)
Rayo | vidas: 2 | arma: LASER (10 de impacto)
Rayo dispara: MISIL (25 de impacto)
```

## Si algo falla

- `NoClassDefFoundError: arcade/modelo/Nave` al ejecutar el cliente: falta el JAR de `arcade-modelo` en el classpath (`-cp`).
- `package arcade.modelo does not exist`: revisa que la primera línea de `Nave.java` sea `package arcade.modelo;`.
- `Could not find artifact es.iespuerto.arcade:arcade-modelo`: estás ejecutando Maven dentro de un módulo. Vuelve a la carpeta `04-hangar`.
- El cliente muestra algo como `arcade.modelo.Nave@26c1c4`: falta el TODO 6 (`toString`).
