package es.uclm.iso2.becas.dominio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Apartado 6 del paso 2: casos de prueba para <em>Each Use</em> (EU-01 a EU-22). Cada valor del
 * apartado 4 aparece al menos una vez y cada valor inválido va en un caso propio.
 */
@DisplayName("Each Use (apartado 6): EU-01 a EU-22")
class AsignadorBecaEachUseTest {

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("EU-01 a EU-11: un dato inválido lanza DatosEstudianteInvalidosException")
    @CsvSource(nullValues = "null", delimiter = ';', textBlock = """
            EU-01; null;  0;     0;     0;   0; notaMedia;         La nota media no puede estar vacía
            EU-02; -0.01; 0;     0;     0;   0; notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido -0.01)
            EU-03; 10.01; 0;     0;     0;   0; notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido 10.01)
            EU-04; 7.125; 0;     0;     0;   0; notaMedia;         La nota media admite como máximo dos decimales (se ha recibido 7.125)
            EU-05; 8.50;  null;  0;     0;   0; rentaFamiliar;     La renta familiar no puede estar vacía
            EU-06; 8.50;  -0.01; 0;     0;   0; rentaFamiliar;     La renta familiar no puede ser negativa (se ha recibido -0.01)
            EU-07; 8.50;  0;     null;  0;   0; distanciaKm;       La distancia al campus no puede estar vacía
            EU-08; 8.50;  0;     -0.01; 0;   0; distanciaKm;       La distancia al campus no puede ser negativa (se ha recibido -0.01)
            EU-09; 8.50;  0;     0;     -1;  0; gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido -1)
            EU-10; 8.50;  0;     0;     101; 0; gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido 101)
            EU-11; 8.50;  0;     0;     0;  -1; numeroHermanos;    El número de hermanos no puede ser negativo (se ha recibido -1)
            """)
    void datoInvalido(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                      String campo, String mensaje) {
        CasosBeca.comprobarDatoInvalido(id, nota, renta, distancia, discapacidad, hermanos, campo, mensaje);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("EU-12 a EU-21: datos válidos dan la beca esperada")
    @CsvSource(delimiter = ';', textBlock = """
            EU-12; 8.50;  29999.99; 0;     0;   0;  EXCELENCIA
            EU-13; 10;    30000;    50;    32;  2;  NINGUNA
            EU-14; 8.49;  19999.99; 50.01; 0;   0;  RESIDENCIA
            EU-15; 6.50;  20000;    300;   33;  2;  INCLUSION
            EU-16; 6.49;  14999.99; 300;   0;   3;  FAMILIA_NUMEROSA
            EU-17; 5.00;  15000;    0;     100; 20; INCLUSION
            EU-18; 4.99;  0;        50.01; 100; 20; NINGUNA
            EU-19; 0;     1000000;  50;    32;  0;  NINGUNA
            EU-20; 8.45;  0;        300;   0;   0;  RESIDENCIA
            EU-21; 8.500; 14999.99; 0;     33;  3;  EXCELENCIA
            """)
    void datosValidos(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                      TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @Test
    @DisplayName("EU-22: estudiante nulo lanza NullPointerException")
    void estudianteNulo() {
        CasosBeca.comprobarEstudianteNulo("EU-22");
    }
}
