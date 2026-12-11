import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Comprobador de la práctica guiada «Pantalla de arranque» (lección 01).
 *
 * <p>Compila {@code src/main/java/MisionMarte.java}, lo ejecuta y revisa los 6 TODO.
 * Se ejecuta desde la carpeta {@code 01-arranque} con:
 * {@code mvn test}</p>
 */
class ComprobarArranque {

    private static final Path FUENTE = Path.of("src", "main", "java", "MisionMarte.java");


    /**
     * Ejecuta todas las comprobaciones y muestra el resultado.
     *
     * @throws Exception si no se puede leer o ejecutar el programa
     */
    @Test
    void comprobar() throws Exception {
        if (!Files.exists(FUENTE)) {
            System.out.println("No encuentro " + FUENTE + ". Ejecuta mvn test desde la carpeta 01-arranque.");
            fail("No encuentro el archivo: ejecuta mvn test desde la carpeta del proyecto.");
        }
        String codigo = Files.readString(FUENTE, StandardCharsets.UTF_8);
        Path destino = Files.createTempDirectory("arranque");
        if (!compilar(destino)) {
            System.out.println();
            System.out.println("[FALLO] MisionMarte.java no compila. Lee el primer error, corrigelo y vuelve a comprobar.");
            System.out.println("PRUEBAS SUPERADAS: 0 / 6");
            fail("El programa no compila: lee el primer error, corrígelo y vuelve a ejecutar mvn test.");
        }
        List<String> salida = ejecutar(destino);

        int superadas = 0;
        superadas += prueba(1, "Comentario Javadoc con @author",
                Pattern.compile("/\\*\\*(?:(?!\\*/).)*@author\\s+(?!TODO)\\S+(?:(?!\\*/).)*\\*/\\s*public\\s+class\\s+MisionMarte",
                        Pattern.DOTALL).matcher(codigo).find());
        superadas += prueba(2, "Titulo *** ASTRO PIXEL ***", salida.contains("*** ASTRO PIXEL ***"));
        superadas += prueba(3, "Linea Piloto: con tu nombre",
                salida.stream().anyMatch(l -> l.startsWith("Piloto: ") && !l.substring(8).isBlank()));
        superadas += prueba(4, "Version de Java", salida.contains("Java " + Runtime.version().feature()));
        superadas += prueba(5, "Sistema operativo", salida.contains("Sistema: " + System.getProperty("os.name")));
        superadas += prueba(6, "Ultima linea: Pulsa START para despegar",
                !salida.isEmpty() && salida.get(salida.size() - 1).equals("Pulsa START para despegar"));

        System.out.println();
        System.out.println("PRUEBAS SUPERADAS: " + superadas + " / 6");
        if (superadas == 6) {
            System.out.println("NIVEL COMPLETADO. Ya puedes compilar con javac y generar el Javadoc.");
        }
        assertEquals(6, superadas, "Hay TODO en [FALLO]: lee qué TODO indica, corrígelo y vuelve a ejecutar mvn test.");
    }

    private static boolean compilar(Path destino) {
        JavaCompiler compilador = ToolProvider.getSystemJavaCompiler();
        int codigo = compilador.run(null, null, null, "-encoding", "UTF-8", "-d", destino.toString(), FUENTE.toString());
        return codigo == 0;
    }

    private static List<String> ejecutar(Path destino) throws Exception {
        PrintStream original = System.out;
        ByteArrayOutputStream capturada = new ByteArrayOutputStream();
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {destino.toUri().toURL()});
             PrintStream temporal = new PrintStream(capturada, true, StandardCharsets.UTF_8)) {
            System.setOut(temporal);
            Class<?> clase = cargador.loadClass("MisionMarte");
            clase.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        } catch (ReflectiveOperationException | IOException e) {
            System.setOut(original);
            System.out.println("[FALLO] El programa se ha detenido con un error: " + e.getCause());
        } finally {
            System.setOut(original);
        }
        List<String> lineas = new ArrayList<>();
        for (String linea : capturada.toString(StandardCharsets.UTF_8).split("\\R")) {
            if (!linea.isEmpty()) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    private static int prueba(int todo, String descripcion, boolean superada) {
        System.out.println((superada ? "[ OK ] " : "[FALLO] ") + "TODO " + todo + " - " + descripcion);
        return superada ? 1 : 0;
    }
}
