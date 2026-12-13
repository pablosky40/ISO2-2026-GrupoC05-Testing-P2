package es.uclm.iso2.becas.dominio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Apartado 8 del paso 2: cobertura de decisiones (CD-01 a CD-15). Cada una de las 14 decisiones
 * (D1 a D14) toma una vez el valor verdadero y otra el falso.
 */
@DisplayName("Cobertura de decisiones (apartado 8): CD-01 a CD-15")
class AsignadorBecaDecisionesTest {

    @ParameterizedTest(name = "{0} ({1}): nota={2}, renta={3}, distancia={4}, discapacidad={5}, hermanos={6}")
    @DisplayName("CD-01 a CD-09: decisiones D1 a D9 del constructor de Estudiante")
    @CsvSource(nullValues = "null", delimiter = ';', textBlock = """
            CD-01; D1 = V;         null;  0;    0;     0;   0;  notaMedia;         La nota media no puede estar vacía
            CD-02; D1 = F, D2 = V; 10.01; 0;    0;     0;   0;  notaMedia;         La nota media tiene que estar entre 0 y 10 (se ha recibido 10.01)
            CD-03; D2 = F, D3 = V; 7.125; 0;    0;     0;   0;  notaMedia;         La nota media admite como máximo dos decimales (se ha recibido 7.125)
            CD-04; D3 = F, D4 = V; 8.50;  null; 0;     0;   0;  rentaFamiliar;     La renta familiar no puede estar vacía
            CD-05; D4 = F, D5 = V; 8.50;  -0.01; 0;    0;   0;  rentaFamiliar;     La renta familiar no puede ser negativa (se ha recibido -0.01)
            CD-06; D5 = F, D6 = V; 8.50;  0;    null;  0;   0;  distanciaKm;       La distancia al campus no puede estar vacía
            CD-07; D6 = F, D7 = V; 8.50;  0;    -0.01; 0;   0;  distanciaKm;       La distancia al campus no puede ser negativa (se ha recibido -0.01)
            CD-08; D7 = F, D8 = V; 8.50;  0;    0;     101; 0;  gradoDiscapacidad; El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido 101)
            CD-09; D8 = F, D9 = V; 8.50;  0;    0;     0;   -1; numeroHermanos;    El número de hermanos no puede ser negativo (se ha recibido -1)
            """)
    void decisionesDelConstructor(String id, String decisiones, String nota, String renta, String distancia,
                                  int discapacidad, int hermanos, String campo, String mensaje) {
        CasosBeca.comprobarDatoInvalido(id + " (" + decisiones + ")", nota, renta, distancia, discapacidad, hermanos,
                campo, mensaje);
    }

    @Test
    @DisplayName("CD-10 (D10 = V): estudiante nulo lanza NullPointerException")
    void estudianteNulo() {
        CasosBeca.comprobarEstudianteNulo("CD-10");
    }

    @ParameterizedTest(name = "{0} ({1}): nota={2}, renta={3}, distancia={4}, discapacidad={5}, hermanos={6} -> {7}")
    @DisplayName("CD-11 a CD-15: decisiones D11 a D14 de asignarBeca")
    @CsvSource(delimiter = ';', textBlock = """
            CD-11; D1 a D10 = F, D11 = V; 8.50; 29999.99; 0;     0;  0; EXCELENCIA
            CD-12; D11 = F, D12 = V;      6.50; 19999.99; 50.01; 0;  0; RESIDENCIA
            CD-13; D12 = F, D13 = V;      5.00; 30000;    0;     33; 0; INCLUSION
            CD-14; D13 = F, D14 = V;      5.00; 14999.99; 0;     0;  3; FAMILIA_NUMEROSA
            CD-15; D14 = F;               5.00; 30000;    0;     0;  0; NINGUNA
            """)
    void decisionesDeAsignarBeca(String id, String decisiones, String nota, String renta, String distancia,
                                 int discapacidad, int hermanos, TipoBeca esperada)
            throws DatosEstudianteInvalidosException {
        CasosBeca.comprobarBeca(id + " (" + decisiones + ")", nota, renta, distancia, discapacidad, hermanos,
                esperada);
    }
}
