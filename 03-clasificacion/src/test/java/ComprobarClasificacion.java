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
 * Comprobador de la práctica guiada «Clasificación de la recreativa» (lección 03).
 * Se ejecuta desde la carpeta 03-clasificacion con: java comprobar/ComprobarClasificacion.java
 */
class ComprobarClasificacion {

    private static final Path FUENTE = Path.of("src", "main", "java", "Clasificacion.java");
    private static Class<?> clase;


    /**
     * Compila Clasificacion.java y comprueba los 6 TODO.
     *
     * @throws Exception si no se puede preparar la comprobación
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 03-clasificacion.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        Path destino = Files.createTempDirectory("practica");
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        if (codigo != 0) {
            System.out.println();
            System.out.println("[FALLO] Clasificacion.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()})) {
            clase = cargador.loadClass("Clasificacion");
            int superadas = 0;
            superadas += prueba(1, "medalla con if", () -> eq(llamar("medalla", 1000), "ORO") && eq(llamar("medalla", 999), "PLATA")
                    && eq(llamar("medalla", 500), "PLATA") && eq(llamar("medalla", 1), "BRONCE") && eq(llamar("medalla", 0), "SIN MEDALLA"));
            superadas += prueba(2, "nombreNivel con switch", () -> eq(llamar("nombreNivel", 1), "Orbita") && eq(llamar("nombreNivel", 3), "Marte")
                    && lanza("nombreNivel", 7, IllegalArgumentException.class, "nivel no valido: 7"));
            superadas += prueba(3, "total con for", () -> eq(llamar("total", (Object) new int[] {450, 1200, 80, 730}), 2460)
                    && eq(llamar("total", (Object) new int[0]), 0));
            superadas += prueba(4, "mejor con for-each", () -> eq(llamar("mejor", (Object) new int[] {450, 1200, 80, 730}), 1200)
                    && eq(llamar("mejor", (Object) new int[0]), 0));
            superadas += prueba(5, "primeraSobre con break", () -> eq(llamar("primeraSobre", new int[] {450, 1200, 80, 1730}, 1000), 1)
                    && eq(llamar("primeraSobre", new int[] {10, 20}, 1000), -1));
            superadas += prueba(6, "leerPuntos con try-catch", () -> eq(llamar("leerPuntos", "250"), 250)
                    && eq(llamar("leerPuntos", "mucho"), 0) && eq(llamar("leerPuntos", "-5"), 0));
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

    private static boolean lanza(String nombre, Object arg, Class<? extends Throwable> tipo, String mensaje) throws Exception {
        try {
            llamar(nombre, arg);
        } catch (InvocationTargetException e) {
            return tipo.isInstance(e.getCause()) && mensaje.equals(e.getCause().getMessage());
        }
        return false;
    }
}
