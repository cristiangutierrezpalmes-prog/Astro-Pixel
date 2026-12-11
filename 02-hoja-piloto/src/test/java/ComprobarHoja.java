import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import javax.tools.ToolProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Comprobador de la práctica guiada «Hoja de piloto» (lección 02).
 * Se ejecuta desde la carpeta 02-hoja-piloto con: java comprobar/ComprobarHoja.java
 */
class ComprobarHoja {

    private static final Path FUENTE = Path.of("src", "main", "java", "HojaPiloto.java");
    private static Class<?> clase;


    /**
     * Compila HojaPiloto.java y comprueba los 6 TODO.
     *
     * @throws Exception si no se puede preparar la comprobación
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 02-hoja-piloto.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        Path destino = Files.createTempDirectory("hoja");
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        if (codigo != 0) {
            System.out.println();
            System.out.println("[FALLO] HojaPiloto.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()})) {
            clase = cargador.loadClass("HojaPiloto");
            int superadas = 0;
            superadas += prueba(1, "Constante PUNTOS_POR_ENEMIGO = 50", ComprobarHoja::constante);
            superadas += prueba(2, "calcularPuntos", () -> eq(llamar("calcularPuntos", 3, 0), 150)
                    && eq(llamar("calcularPuntos", 4, 25), 225));
            superadas += prueba(3, "litrosEnteros", () -> eq(llamar("litrosEnteros", 75.9), 75)
                    && eq(llamar("litrosEnteros", 10.0), 10));
            superadas += prueba(4, "medalla", () -> eq(llamar("medalla", 300), "ORO")
                    && eq(llamar("medalla", 150), "PLATA") && eq(llamar("medalla", 149), "BRONCE"));
            superadas += prueba(5, "formatearNombre", () -> eq(llamar("formatearNombre", "  rayo "), "Rayo")
                    && eq(llamar("formatearNombre", "cometa"), "Cometa"));
            superadas += prueba(6, "main lee los datos y muestra la hoja", () -> ejecutarMain("  rayo \n3\n75.9\n")
                    .contains("Piloto: Rayo | Puntos: 150 | Medalla: PLATA | Combustible: 75 litros"));
            System.out.println();
            System.out.println("PRUEBAS SUPERADAS: " + superadas + " / 6");
            if (superadas == 6) {
                System.out.println("NIVEL COMPLETADO. Ya puedes ejecutar tu programa con mvn -q compile exec:java");
            }
            assertEquals(6, superadas, "Hay TODO en [FALLO]: lee qué TODO indica, corrígelo y vuelve a ejecutar mvn test.");
        }
    }

    private interface Comprobacion {
        boolean ejecutar() throws Exception;
    }

    private static int prueba(int todo, String descripcion, Comprobacion c) {
        boolean ok;
        String detalle = "";
        try {
            ok = c.ejecutar();
        } catch (InvocationTargetException e) {
            ok = false;
            detalle = " (error: " + e.getCause() + ")";
        } catch (Exception e) {
            ok = false;
            detalle = " (" + e.getClass().getSimpleName() + ")";
        }
        System.out.println((ok ? "[ OK ] " : "[FALLO] ") + "TODO " + todo + " - " + descripcion + detalle);
        return ok ? 1 : 0;
    }

    private static boolean constante() throws Exception {
        Field f = clase.getDeclaredField("PUNTOS_POR_ENEMIGO");
        int m = f.getModifiers();
        f.setAccessible(true);
        return Modifier.isStatic(m) && Modifier.isFinal(m) && f.getType() == int.class && f.getInt(null) == 50;
    }

    private static Object llamar(String nombre, Object... args) throws Exception {
        for (Method m : clase.getDeclaredMethods()) {
            if (m.getName().equals(nombre) && m.getParameterCount() == args.length) {
                m.setAccessible(true);
                return m.invoke(null, args);
            }
        }
        throw new NoSuchMethodException(nombre);
    }

    private static boolean eq(Object a, Object b) {
        return Objects.equals(a, b);
    }

    private static String ejecutarMain(String entrada) throws Exception {
        InputStream in = System.in;
        PrintStream out = System.out;
        ByteArrayOutputStream capturada = new ByteArrayOutputStream();
        try (PrintStream temporal = new PrintStream(capturada, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(temporal);
            clase.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        } finally {
            System.setIn(in);
            System.setOut(out);
        }
        return capturada.toString(StandardCharsets.UTF_8);
    }
}
