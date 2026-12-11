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
 * Comprobador de la práctica guiada «Tabla de récords» (lección 05).
 * Se ejecuta desde la carpeta 05-records con: java comprobar/ComprobarRecords.java
 */
class ComprobarRecords {

    private static final Path FUENTE = Path.of("src", "main", "java", "Records.java");
    private static Class<?> clase;


    /**
     * Compila Records.java y comprueba los 6 TODO.
     *
     * @throws Exception si no se puede preparar la comprobación
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 05-records.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        Path destino = Files.createTempDirectory("practica");
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        if (codigo != 0) {
            System.out.println();
            System.out.println("[FALLO] Records.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()})) {
            clase = cargador.loadClass("Records");
            int superadas = 0;
            Path dir = Files.createTempDirectory("records");
            Path txt = dir.resolve("records.txt");
            Path bin = dir.resolve("puntos.dat");
            superadas += prueba(1, "formatear con String.format", () -> eq(llamar("formatear", "Rayo", 1250), "Rayo     001250")
                    && eq(llamar("formatear", "Cometa", 7), "Cometa   000007"));
            superadas += prueba(2, "anadir crea y amplia el fichero", () -> {
                llamar("anadir", txt, "Rayo", 1250);
                llamar("anadir", txt, "Cometa", 980);
                llamar("anadir", txt, "Nova", 1430);
                return Files.exists(txt) && Files.readAllLines(txt).equals(java.util.List.of("Rayo;1250", "Cometa;980", "Nova;1430"));
            });
            superadas += prueba(3, "contar lineas", () -> eq(llamar("contar", Files.writeString(dir.resolve("tres.txt"), "a;1\nb;2\nc;3\n")), 3)
                    && eq(llamar("contar", dir.resolve("no-existe.txt")), 0));
            superadas += prueba(4, "mejor con BufferedReader", () -> eq(llamar("mejor", Files.writeString(dir.resolve("m.txt"), "Rayo;1250\nNova;1430\nCometa;980\n")),
                    "Nova     001430") && eq(llamar("mejor", Files.writeString(dir.resolve("vacio.txt"), "")), ""));
            superadas += prueba(5, "guardarBinario con DataOutputStream", () -> {
                llamar("guardarBinario", bin, new int[] {1250, 980, 1430});
                try (java.io.DataInputStream in = new java.io.DataInputStream(Files.newInputStream(bin))) {
                    return Files.size(bin) == 16 && in.readInt() == 3 && in.readInt() == 1250 && in.readInt() == 980 && in.readInt() == 1430;
                }
            });
            superadas += prueba(6, "leerBinario con DataInputStream", () -> {
                Path otro = dir.resolve("otro.dat");
                try (java.io.DataOutputStream out = new java.io.DataOutputStream(Files.newOutputStream(otro))) {
                    out.writeInt(2);
                    out.writeInt(7);
                    out.writeInt(99);
                }
                return java.util.Arrays.equals((int[]) llamar("leerBinario", otro), new int[] {7, 99});
            });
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
}
