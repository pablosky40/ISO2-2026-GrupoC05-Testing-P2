package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Apartado 7 del paso 2: <em>pairwise</em> (92 casos). Los 80 casos válidos (PW-01 a PW-80) están en
 * {@code pairwise-validos.csv} y los 12 inválidos son los de Each Use (EU-01 a EU-11 y EU-22).
 */
@DisplayName("Pairwise (apartado 7): PW-01 a PW-80 y los 12 casos inválidos")
class AsignadorBecaPairwiseTest {

    private static final String FICHERO = "/pairwise-validos.csv";

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("PW-01 a PW-80: combinaciones de valores válidos")
    @CsvFileSource(resources = FICHERO, delimiter = ';', numLinesToSkip = 1)
    void casosValidos(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                      TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5}")
    @DisplayName("EU-01 a EU-11: los valores inválidos van en casos sueltos")
    @CsvSource(nullValues = "null", delimiter = ';', textBlock = """
            EU-01; null;  0;     0;     0;   0;  notaMedia;         La nota media no puede estar vacía
            EU-02; -0.01; 0;     0;     0;   0;  notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido -0.01)
            EU-03; 10.01; 0;     0;     0;   0;  notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido 10.01)
            EU-04; 7.125; 0;     0;     0;   0;  notaMedia;         La nota media admite como máximo dos decimales (se ha recibido 7.125)
            EU-05; 8.50;  null;  0;     0;   0;  rentaFamiliar;     La renta familiar no puede estar vacía
            EU-06; 8.50;  -0.01; 0;     0;   0;  rentaFamiliar;     La renta familiar no puede ser negativa (se ha recibido -0.01)
            EU-07; 8.50;  0;     null;  0;   0;  distanciaKm;       La distancia al campus no puede estar vacía
            EU-08; 8.50;  0;     -0.01; 0;   0;  distanciaKm;       La distancia al campus no puede ser negativa (se ha recibido -0.01)
            EU-09; 8.50;  0;     0;     -1;  0;  gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido -1)
            EU-10; 8.50;  0;     0;     101; 0;  gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido 101)
            EU-11; 8.50;  0;     0;     0;   -1; numeroHermanos;    El número de hermanos no puede ser negativo (se ha recibido -1)
            """)
    void casosInvalidos(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                        String campo, String mensaje) {
        CasosBeca.comprobarDatoInvalido(id, nota, renta, distancia, discapacidad, hermanos, campo, mensaje);
    }

    @Test
    @DisplayName("EU-22: estudiante nulo")
    void estudianteNulo() {
        CasosBeca.comprobarEstudianteNulo("EU-22");
    }

    /**
     * Comprueba lo que dice el apartado 7.2: los 80 casos válidos cubren los 344 pares de valores. Si
     * alguien cambia el fichero y deja un par sin cubrir, esta prueba falla.
     */
    @Test
    @DisplayName("Los 80 casos válidos cubren los 344 pares de valores")
    void cubreTodosLosPares() throws IOException {
        List<List<String>> valores = List.of(
                List.of("0", "4.99", "5.00", "6.49", "6.50", "8.45", "8.49", "8.50", "8.500", "10"),
                List.of("0", "14999.99", "15000", "19999.99", "20000", "29999.99", "30000", "1000000"),
                List.of("0", "50", "50.01", "300"),
                List.of("0", "32", "33", "100"),
                List.of("0", "2", "3", "20"));
        Set<String> cubiertos = new HashSet<>();
        int filas = 0;
        try (InputStream entrada = Objects.requireNonNull(getClass().getResourceAsStream(FICHERO));
             BufferedReader lector = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
            lector.readLine();
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] celdas = linea.split(";");
                filas++;
                for (int i = 0; i < 5; i++) {
                    for (int j = i + 1; j < 5; j++) {
                        cubiertos.add(i + "=" + celdas[i + 1] + "|" + j + "=" + celdas[j + 1]);
                    }
                }
            }
        }
        int esperados = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                for (String a : valores.get(i)) {
                    for (String b : valores.get(j)) {
                        esperados++;
                        assertTrue(cubiertos.contains(i + "=" + a + "|" + j + "=" + b),
                                "Par sin cubrir: variable " + i + " = " + a + ", variable " + j + " = " + b);
                    }
                }
            }
        }

        assertEquals(80, filas);
        assertEquals(344, esperados);
    }
}
