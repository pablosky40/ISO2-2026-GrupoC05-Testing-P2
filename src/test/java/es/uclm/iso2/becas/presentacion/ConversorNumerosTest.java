package es.uclm.iso2.becas.presentacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Pruebas complementarias de {@link ConversorNumeros}: convierte el texto de la consola en números
 * (decisiones A3 y A4 del apartado 8.3 del paso 2).
 */
@DisplayName("ConversorNumeros (apartado 8.3, A3 y A4)")
class ConversorNumerosTest {

    private final ConversorNumeros conversor = new ConversorNumeros();

    @ParameterizedTest(name = "«{0}» -> {1}")
    @DisplayName("aDecimal admite coma o punto y quita los espacios")
    @CsvSource(delimiter = ';', textBlock = """
            '8,45';      8.45
            '8.45';      8.45
            ' 14999,99 '; 14999.99
            '8,500';     8.500
            """)
    void aDecimalValido(String texto, String esperado) throws FormatoNumeroInvalidoException {
        assertEquals(new BigDecimal(esperado), conversor.aDecimal("la nota media", texto));
    }

    @ParameterizedTest(name = "«{0}» -> {1}")
    @DisplayName("aEntero quita los espacios")
    @CsvSource(delimiter = ';', textBlock = """
            '33';   33
            ' 3 ';  3
            '-1';   -1
            """)
    void aEnteroValido(String texto, int esperado) throws FormatoNumeroInvalidoException {
        assertEquals(esperado, conversor.aEntero("el número de hermanos", texto));
    }

    @ParameterizedTest(name = "«{0}» no es un decimal")
    @DisplayName("aDecimal: texto vacío o que no es un número")
    @CsvSource(delimiter = ';', textBlock = """
            '';      «» no es un valor válido para la renta familiar
            '   ';   «   » no es un valor válido para la renta familiar
            '8.5.1'; «8.5.1» no es un valor válido para la renta familiar
            'tres';  «tres» no es un valor válido para la renta familiar
            """)
    void aDecimalInvalido(String texto, String mensaje) {
        FormatoNumeroInvalidoException e = assertThrows(FormatoNumeroInvalidoException.class,
                () -> conversor.aDecimal("la renta familiar", texto));

        assertEquals(mensaje, e.getMessage());
        assertEquals("la renta familiar", e.getCampo());
    }

    @ParameterizedTest(name = "«{0}» no es un entero")
    @DisplayName("aEntero: texto vacío o que no es un entero")
    @CsvSource(delimiter = ';', textBlock = """
            '';     «» no es un valor válido para el número de hermanos
            'tres'; «tres» no es un valor válido para el número de hermanos
            '2,5';  «2,5» no es un valor válido para el número de hermanos
            """)
    void aEnteroInvalido(String texto, String mensaje) {
        FormatoNumeroInvalidoException e = assertThrows(FormatoNumeroInvalidoException.class,
                () -> conversor.aEntero("el número de hermanos", texto));

        assertEquals(mensaje, e.getMessage());
        assertEquals("el número de hermanos", e.getCampo());
    }

    @ParameterizedTest(name = "{0}: texto nulo")
    @DisplayName("A3: un texto nulo se trata como vacío en los dos métodos")
    @CsvSource(delimiter = ';', textBlock = """
            aDecimal; la distancia
            aEntero;  el grado de discapacidad
            """)
    void textoNulo(String metodo, String campo) {
        Executable conversion = "aDecimal".equals(metodo)
                ? () -> conversor.aDecimal(campo, null)
                : () -> conversor.aEntero(campo, null);

        FormatoNumeroInvalidoException e = assertThrows(FormatoNumeroInvalidoException.class, conversion);

        assertEquals("«» no es un valor válido para " + campo, e.getMessage());
        assertEquals(campo, e.getCampo());
    }
}
