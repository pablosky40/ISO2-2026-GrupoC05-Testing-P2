package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Apartado 2 del paso 2, unidad de prueba {@code Estudiante}: el constructor guarda los datos tal
 * como llegan y acepta los valores límite válidos del apartado 4.
 */
@DisplayName("Unidad Estudiante (apartado 2)")
class EstudianteTest {

    @Test
    @DisplayName("Guarda los cinco datos y los devuelve con sus getters")
    void guardaLosDatos() throws DatosEstudianteInvalidosException {
        Estudiante estudiante = new Estudiante(new BigDecimal("8.45"), new BigDecimal("14999.99"),
                new BigDecimal("50.01"), 33, 3);

        assertEquals(new BigDecimal("8.45"), estudiante.getNotaMedia());
        assertEquals(new BigDecimal("14999.99"), estudiante.getRentaFamiliar());
        assertEquals(new BigDecimal("50.01"), estudiante.getDistanciaKm());
        assertEquals(33, estudiante.getGradoDiscapacidad());
        assertEquals(3, estudiante.getNumeroHermanos());
    }

    @ParameterizedTest(name = "nota={0}, renta={1}, distancia={2}, discapacidad={3}, hermanos={4}")
    @DisplayName("Acepta los valores válidos extremos del apartado 4 y 8,500 (CJ: tres decimales con cero final)")
    @CsvSource(delimiter = ';', textBlock = """
            0;     0;        0;  0;   0
            10;    1000000;  300; 100; 20
            8.500; 29999.99; 50; 32;  2
            """)
    void aceptaLimitesValidos(String nota, String renta, String distancia, int discapacidad, int hermanos)
            throws DatosEstudianteInvalidosException {
        Estudiante estudiante = CasosBeca.estudiante(nota, renta, distancia, discapacidad, hermanos);

        assertEquals(new BigDecimal(nota), estudiante.getNotaMedia());
        assertEquals(new BigDecimal(renta), estudiante.getRentaFamiliar());
        assertEquals(new BigDecimal(distancia), estudiante.getDistanciaKm());
        assertEquals(discapacidad, estudiante.getGradoDiscapacidad());
        assertEquals(hermanos, estudiante.getNumeroHermanos());
    }

    @ParameterizedTest(name = "{0}")
    @DisplayName("TipoBeca: cada beca tiene el nombre y la prestación del enunciado")
    @CsvSource(delimiter = ';', textBlock = """
            EXCELENCIA;       Beca de Excelencia;       Exención total de tasas y dotación de 1.000 €
            RESIDENCIA;       Beca de Residencia;       Exención total de tasas y ayuda de alojamiento
            INCLUSION;        Beca de Inclusión;        Exención total de tasas y dotación de apoyo tecnológico
            FAMILIA_NUMEROSA; Beca de Familia Numerosa; Exención total de tasas
            NINGUNA;          Sin beca;                 No cumple los requisitos de ninguna beca
            """)
    void tipoBecaDescribeLaPrestacion(TipoBeca beca, String nombre, String prestacion) {
        assertEquals(nombre, beca.getNombre());
        assertEquals(prestacion, beca.getPrestacion());
    }
}
