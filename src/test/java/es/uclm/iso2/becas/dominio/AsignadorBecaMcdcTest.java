package es.uclm.iso2.becas.dominio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Apartado 9 del paso 2: MC/DC con cortocircuito (conjunto final del apartado 9.3, 29 casos). Cada
 * condición de las decisiones compuestas cambia por sí sola el resultado de su decisión, con los
 * pares en el valor límite.
 */
@DisplayName("MC/DC (apartado 9): MC-01 a MC-21 y CD de una condición")
class AsignadorBecaMcdcTest {

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("D11 Excelencia: MC-01 a MC-03")
    @CsvSource(delimiter = ';', textBlock = """
            MC-01; 8.50; 29999.99; 0; 0; 0; EXCELENCIA
            MC-02; 8.49; 29999.99; 0; 0; 0; NINGUNA
            MC-03; 8.50; 30000;    0; 0; 0; NINGUNA
            """)
    void excelencia(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                    TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("D12 Residencia: MC-04 a MC-08")
    @CsvSource(delimiter = ';', textBlock = """
            MC-04; 6.50; 19999.99; 50.01; 0; 0; RESIDENCIA
            MC-05; 6.49; 19999.99; 50.01; 0; 0; NINGUNA
            MC-06; 8.50; 30000;    50.01; 0; 0; NINGUNA
            MC-07; 6.50; 20000;    50.01; 0; 0; NINGUNA
            MC-08; 6.50; 19999.99; 50;    0; 0; NINGUNA
            """)
    void residencia(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                    TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("D13 Inclusión: MC-09 a MC-11")
    @CsvSource(delimiter = ';', textBlock = """
            MC-09; 5.00; 30000; 0; 33; 0; INCLUSION
            MC-10; 5.00; 30000; 0; 32; 0; NINGUNA
            MC-11; 4.99; 30000; 0; 33; 0; NINGUNA
            """)
    void inclusion(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                   TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("D14 Familia numerosa: MC-12 a MC-15")
    @CsvSource(delimiter = ';', textBlock = """
            MC-12; 5.00; 14999.99; 0; 0; 3; FAMILIA_NUMEROSA
            MC-13; 4.99; 14999.99; 0; 0; 3; NINGUNA
            MC-14; 5.00; 15000;    0; 0; 3; NINGUNA
            MC-15; 5.00; 14999.99; 0; 0; 2; NINGUNA
            """)
    void familiaNumerosa(String id, String nota, String renta, String distancia, int discapacidad, int hermanos,
                         TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5}")
    @DisplayName("D2 (nota < 0 || nota > 10) y D8 (discapacidad < 0 || discapacidad > 100): casos verdaderos")
    @CsvSource(delimiter = ';', textBlock = """
            MC-16; -0.01; 0; 0; 0;   0; notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido -0.01)
            MC-17; 10.01; 0; 0; 0;   0; notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido 10.01)
            MC-19; 8.50;  0; 0; -1;  0; gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido -1)
            MC-20; 8.50;  0; 0; 101; 0; gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido 101)
            """)
    void decisionesCompuestasVerdaderas(String id, String nota, String renta, String distancia, int discapacidad,
                                        int hermanos, String campo, String mensaje) {
        CasosBeca.comprobarDatoInvalido(id, nota, renta, distancia, discapacidad, hermanos, campo, mensaje);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5} -> {6}")
    @DisplayName("D2 y D8: casos falsos (MC-18 y MC-21)")
    @CsvSource(delimiter = ';', textBlock = """
            MC-18; 10;   0;     0; 0;   0; EXCELENCIA
            MC-21; 5.00; 30000; 0; 100; 0; INCLUSION
            """)
    void decisionesCompuestasFalsas(String id, String nota, String renta, String distancia, int discapacidad,
                                    int hermanos, TipoBeca esperada) throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id, nota, renta, distancia, discapacidad, hermanos, esperada);
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, distancia={3}, discapacidad={4}, hermanos={5}")
    @DisplayName("Decisiones de una condición (apartado 9.1): CD-01, CD-03 a CD-07 y CD-09")
    @CsvSource(nullValues = "null", delimiter = ';', textBlock = """
            CD-01; null;  0;     0;     0; 0;  notaMedia;      La nota media no puede estar vacía
            CD-03; 7.125; 0;     0;     0; 0;  notaMedia;      La nota media admite como máximo dos decimales (se ha recibido 7.125)
            CD-04; 8.50;  null;  0;     0; 0;  rentaFamiliar;  La renta familiar no puede estar vacía
            CD-05; 8.50;  -0.01; 0;     0; 0;  rentaFamiliar;  La renta familiar no puede ser negativa (se ha recibido -0.01)
            CD-06; 8.50;  0;     null;  0; 0;  distanciaKm;    La distancia al campus no puede estar vacía
            CD-07; 8.50;  0;     -0.01; 0; 0;  distanciaKm;    La distancia al campus no puede ser negativa (se ha recibido -0.01)
            CD-09; 8.50;  0;     0;     0; -1; numeroHermanos; El número de hermanos no puede ser negativo (se ha recibido -1)
            """)
    void decisionesDeUnaCondicion(String id, String nota, String renta, String distancia, int discapacidad,
                                  int hermanos, String campo, String mensaje) {
        CasosBeca.comprobarDatoInvalido(id, nota, renta, distancia, discapacidad, hermanos, campo, mensaje);
    }

    @Test
    @DisplayName("CD-10 (D10): estudiante nulo lanza NullPointerException")
    void estudianteNulo() {
        CasosBeca.comprobarEstudianteNulo("CD-10");
    }
}
