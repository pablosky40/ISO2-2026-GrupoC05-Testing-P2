package es.uclm.iso2.becas;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Prueba complementaria del arranque: {@link Main} monta la aplicación con la consola real
 * ({@code System.in} y {@code System.out}, aquí simulados).
 */
@DisplayName("Arranque (Main)")
class MainTest {

    private final InputStream entradaOriginal = System.in;
    private final PrintStream salidaOriginal = System.out;

    @AfterEach
    void restaurarConsola() {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }

    @Test
    @DisplayName("Con un estudiante y «salir», muestra su beca y se despide")
    void arrancaYTermina() {
        System.setIn(new ByteArrayInputStream("6,50\n19999,99\n50,01\n0\n0\nsalir\n"
                .getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));

        Main.main(new String[0]);

        String salida = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Beca asignada: Beca de Residencia (Exención total de tasas y ayuda de alojamiento)"));
        assertTrue(salida.contains("Hasta pronto."));
    }
}
