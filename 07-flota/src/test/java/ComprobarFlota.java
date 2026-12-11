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
 * Comprobador de la práctica guiada «Flota de enemigos» (lección 07).
 * Se ejecuta desde la carpeta 07-flota con: java comprobar/ComprobarFlota.java
 */
class ComprobarFlota {

    private static final Path FUENTE = Path.of("src", "main", "java", "Flota.java");
    private static Class<?> clase;


    /**
     * Compila Flota.java y comprueba los 6 TODO.
     *
     * @throws Exception si no se puede preparar la comprobación
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 07-flota.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        Path destino = Files.createTempDirectory("practica");
        int codigo = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        if (codigo != 0) {
            System.out.println();
            System.out.println("[FALLO] Flota.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()})) {
            clase = cargador.loadClass("Flota");
            int superadas = 0;
            ClassLoader cl = clase.getClassLoader();
            java.util.function.BiFunction<String, Object[], Object> crear = (nombre, valores) -> {
                try {
                    for (java.lang.reflect.Constructor<?> k : cl.loadClass("Flota$" + nombre).getDeclaredConstructors()) {
                        if (k.getParameterCount() == valores.length) {
                            k.setAccessible(true);
                            return k.newInstance(valores);
                        }
                    }
                    throw new IllegalStateException("sin constructor");
                } catch (java.lang.reflect.InvocationTargetException e) {
                    throw new IllegalStateException(e.getCause());
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            };
            superadas += prueba(1, "Dron da 50 puntos", () -> eq(metodo(crear.apply("Dron", new Object[] {"D-1"}), "puntos"), 50));
            superadas += prueba(2, "Blindado valida y guarda el blindaje", () -> {
                Object b = crear.apply("Blindado", new Object[] {"T-9", 40, 5});
                boolean lanza;
                try {
                    crear.apply("Blindado", new Object[] {"T-0", 40, -1});
                    lanza = false;
                } catch (IllegalStateException e) {
                    lanza = e.getCause() instanceof IllegalArgumentException && "blindaje no valido: -1".equals(e.getCause().getMessage());
                }
                return eq(metodo(b, "getBlindaje"), 5) && lanza;
            });
            superadas += prueba(3, "Blindado sobrescribe recibirDisparo", () -> {
                Object b = crear.apply("Blindado", new Object[] {"T-9", 40, 5});
                metodo(b, "recibirDisparo", 15);
                Object c = crear.apply("Blindado", new Object[] {"T-8", 40, 5});
                metodo(c, "recibirDisparo", 3);
                return eq(metodo(b, "getEnergia"), 30) && eq(metodo(c, "getEnergia"), 40);
            });
            superadas += prueba(4, "Jefe: puntos e interfaz Disparable", () -> {
                Object j = crear.apply("Jefe", new Object[] {"Coloso"});
                return eq(metodo(j, "puntos"), 500) && eq(metodo(j, "disparar"), "dispara con potencia 30");
            });
            superadas += prueba(5, "puntosGanados con polimorfismo", () -> {
                Object d = crear.apply("Dron", new Object[] {"D-1"});
                Object b = crear.apply("Blindado", new Object[] {"T-9", 20, 5});
                Object j = crear.apply("Jefe", new Object[] {"Coloso"});
                metodo(d, "recibirDisparo", 25);
                metodo(b, "recibirDisparo", 25);
                metodo(j, "recibirDisparo", 25);
                return eq(llamar("puntosGanados", java.util.List.of(d, b, j)), 170);
            });
            superadas += prueba(6, "describir con switch de patrones", () -> eq(llamar("describir", crear.apply("Dron", new Object[] {"D-1"})), "Dron D-1")
                    && eq(llamar("describir", crear.apply("Blindado", new Object[] {"T-9", 40, 5})), "Blindado T-9 con blindaje 5")
                    && eq(llamar("describir", crear.apply("Jefe", new Object[] {"Coloso"})), "Jefe Coloso dispara con potencia 30"));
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

    private static Object metodo(Object objeto, String nombre, Object... args) throws Exception {
        Class<?> c = objeto.getClass();
        while (c != null) {
            for (Method m : c.getDeclaredMethods()) {
                if (m.getName().equals(nombre) && m.getParameterCount() == args.length) {
                    m.setAccessible(true);
                    return m.invoke(objeto, args);
                }
            }
            c = c.getSuperclass();
        }
        for (Class<?> i : objeto.getClass().getInterfaces()) {
            for (Method m : i.getMethods()) {
                if (m.getName().equals(nombre) && m.getParameterCount() == args.length) {
                    m.setAccessible(true);
                    return m.invoke(objeto, args);
                }
            }
        }
        throw new NoSuchMethodException(nombre);
    }
}
