package es.uclm.iso2.becas.presentacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas complementarias de la consola real: {@link LectorTeclado} (lectura, fin de entrada y error
 * de lectura) y {@link EscritorPantalla}.
 */
@DisplayName("LectorTeclado y EscritorPantalla")
class ConsolaTest {

    @Test
    @DisplayName("LectorTeclado devuelve cada línea sin espacios y, al acabarse, lanza FinDeEntradaException")
    void lectorLeeHastaElFinal() throws FinDeEntradaException {
        LectorTeclado lector = new LectorTeclado(
                new ByteArrayInputStream("  8,45 \nsalir\n".getBytes(StandardCharsets.UTF_8)));

        assertEquals("8,45", lector.leerLinea());
        assertEquals("salir", lector.leerLinea());
        FinDeEntradaException e = assertThrows(FinDeEntradaException.class, lector::leerLinea);
        assertEquals("No hay más datos de entrada", e.getMessage());
    }

    @Test
    @DisplayName("LectorTeclado convierte un error de lectura en FinDeEntradaException con su causa")
    void lectorErrorDeLectura() {
        IOException fallo = new IOException("disco desconectado");
        InputStream rota = new InputStream() {
            @Override
            public int read() throws IOException {
                throw fallo;
            }
        };
        LectorTeclado lector = new LectorTeclado(rota);

        FinDeEntradaException e = assertThrows(FinDeEntradaException.class, lector::leerLinea);

        assertEquals("Error al leer los datos de entrada", e.getMessage());
        assertInstanceOf(IOException.class, e.getCause());
        assertEquals("disco desconectado", e.getCause().getMessage());
    }

    @Test
    @DisplayName("EscritorPantalla escribe el texto, las líneas y los errores con «ERROR: »")
    void escritorEscribe() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        EscritorPantalla escritor = new EscritorPantalla(new PrintStream(bytes, true, StandardCharsets.UTF_8));

        escritor.escribir("Nota media: ");
        escritor.escribirLinea("Hasta pronto.");
        escritor.escribirError("dato inválido");

        String sep = System.lineSeparator();
        assertEquals("Nota media: Hasta pronto." + sep + "ERROR: dato inválido" + sep,
                bytes.toString(StandardCharsets.UTF_8));
    }
}
