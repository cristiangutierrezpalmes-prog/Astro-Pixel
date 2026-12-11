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
 * Comprobador de la práctica guiada «Inventario del hangar» (lección 06).
 * Se ejecuta desde la carpeta 06-inventario con: java comprobar/ComprobarInventario.java
 */
class ComprobarInventario {

    private static final Path FUENTE = Path.of("src", "main", "java", "Hangar.java");
    private static Class<?> clase;


    /**
     * Compila Hangar.java y comprueba los 6 TODO.
     *
     * @throws Exception si no se puede preparar la comprobación
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 06-inventario.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        Path destino = Files.createTempDirectory("practica");
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        if (codigo != 0) {
            System.out.println();
            System.out.println("[FALLO] Hangar.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()})) {
            clase = cargador.loadClass("Hangar");
            int superadas = 0;
            Class<?> reg = clase.getClassLoader().loadClass("Hangar$Registro");
            java.lang.reflect.Constructor<?> nuevo = reg.getDeclaredConstructor(String.class, String.class, int.class);
            nuevo.setAccessible(true);
            java.util.function.Supplier<java.util.List<Object>> datos = () -> {
                try {
                    return new java.util.ArrayList<>(java.util.List.of(nuevo.newInstance("Rayo", "Marte", 1250), nuevo.newInstance("Nova", "Marte", 1430),
                            nuevo.newInstance("Cometa", "Luna", 980), nuevo.newInstance("Astra", "Luna", 300), nuevo.newInstance("Rayo", "Luna", 700)));
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            };
            superadas += prueba(1, "totalMatriz", () -> eq(llamar("totalMatriz", (Object) new int[][] {{0, 1, 0}, {2, 0}, {1, 1, 1, 0}}), 6)
                    && eq(llamar("totalMatriz", (Object) new int[0][0]), 0));
            superadas += prueba(2, "sinRepetidos con TreeSet", () -> eq(llamar("sinRepetidos", java.util.List.of("Rayo", "Nova", "Rayo", "Astra")),
                    java.util.List.of("Astra", "Nova", "Rayo")));
            superadas += prueba(3, "puntosPorZona con TreeMap", () -> {
                Object m = llamar("puntosPorZona", datos.get());
                return m instanceof java.util.TreeMap && m.equals(java.util.Map.of("Luna", 1980, "Marte", 2680));
            });
            superadas += prueba(4, "eliminarBajos con Iterator", () -> {
                java.util.List<Object> l = datos.get();
                return eq(llamar("eliminarBajos", l, 1000), 3) && l.size() == 2;
            });
            superadas += prueba(5, "top3 con stream", () -> eq(llamar("top3", datos.get()), java.util.List.of("Nova", "Rayo", "Cometa")));
            superadas += prueba(6, "codigoValido con regex", () -> eq(llamar("codigoValido", "AP-2027"), true) && eq(llamar("codigoValido", "ap-2027"), false)
                    && eq(llamar("codigoValido", "AP-27"), false) && eq(llamar("codigoValido", "AP-20271"), false));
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
