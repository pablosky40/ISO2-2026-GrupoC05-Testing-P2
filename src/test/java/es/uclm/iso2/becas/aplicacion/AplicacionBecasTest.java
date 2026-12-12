package es.uclm.iso2.becas.aplicacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import es.uclm.iso2.becas.dominio.AsignadorBecaPorReglas;
import es.uclm.iso2.becas.presentacion.ConversorNumeros;
import es.uclm.iso2.becas.presentacion.EntradaDatos;
import es.uclm.iso2.becas.presentacion.FinDeEntradaException;
import es.uclm.iso2.becas.presentacion.SalidaDatos;

/**
 * Apartado 8.3 del paso 2, decisiones de la consola (A1 a A4 y los dos {@code catch}), probadas con
 * dobles de {@link EntradaDatos} y {@link SalidaDatos}.
 */
@DisplayName("Consola AplicacionBecas (apartado 8.3)")
class AplicacionBecasTest {

    /** Doble de la entrada: devuelve las líneas preparadas y, al acabarse, lanza FinDeEntradaException. */
    private static final class EntradaPreparada implements EntradaDatos {
        private final Deque<String> lineas;

        EntradaPreparada(String... lineas) {
            this.lineas = new ArrayDeque<>(List.of(lineas));
        }

        @Override
        public String leerLinea() throws FinDeEntradaException {
            if (lineas.isEmpty()) {
                throw new FinDeEntradaException();
            }
            return lineas.pop();
        }
    }

    /** Doble de la salida: guarda lo escrito y los errores por separado. */
    private static final class SalidaGrabada implements SalidaDatos {
        private final List<String> lineas = new ArrayList<>();
        private final List<String> errores = new ArrayList<>();

        @Override
        public void escribir(String texto) {
            // Las preguntas no se comprueban: solo interesan las respuestas del programa.
        }

        @Override
        public void escribirLinea(String texto) {
            lineas.add(texto);
        }

        @Override
        public void escribirError(String mensaje) {
            errores.add(mensaje);
        }
    }

    private static SalidaGrabada ejecutar(String... lineas) {
        SalidaGrabada salida = new SalidaGrabada();
        new AplicacionBecas(new EntradaPreparada(lineas), salida, new AsignadorBecaPorReglas(),
                new ConversorNumeros()).ejecutar();
        return salida;
    }

    @ParameterizedTest(name = "escribir «{0}» termina el programa")
    @DisplayName("A1 = V y A2: «salir» (sin distinguir mayúsculas) termina el bucle")
    @CsvSource({"salir", "SALIR", "Salir"})
    void salirTermina(String orden) {
        SalidaGrabada salida = ejecutar(orden);

        assertEquals("Hasta pronto.", salida.lineas.get(salida.lineas.size() - 1));
        assertTrue(salida.errores.isEmpty());
        assertFalse(salida.lineas.stream().anyMatch(l -> l.startsWith("Beca asignada")));
    }

    @Test
    @DisplayName("A1 = F y A2 = V: un estudiante con coma decimal y después «salir»")
    void asignaYSigue() {
        SalidaGrabada salida = ejecutar("8,50", "29999,99", "0", "0", "0", "salir");

        assertTrue(salida.lineas.contains(
                "Beca asignada: Beca de Excelencia (Exención total de tasas y dotación de 1.000 €)"));
        assertEquals("Hasta pronto.", salida.lineas.get(salida.lineas.size() - 1));
        assertTrue(salida.errores.isEmpty());
    }

    @ParameterizedTest(name = "{0}")
    @DisplayName("A3 y A4: texto vacío o que no es un número da error y sigue pidiendo datos")
    @CsvSource(delimiter = ';', textBlock = """
            renta vacía (A3, aDecimal);         8,50; '';  0; 0;    0; «» no es un valor válido para la renta familiar
            nota «8.5.1» (A4, aDecimal);        8.5.1; 0;  0; 0;    0; «8.5.1» no es un valor válido para la nota media
            discapacidad vacía (A3, aEntero);   8,50; 0;   0; '  '; 0; «  » no es un valor válido para el grado de discapacidad
            hermanos «tres» (A4, aEntero);      8,50; 0;   0; 0; tres; «tres» no es un valor válido para el número de hermanos
            """)
    void formatoInvalido(String caso, String nota, String renta, String distancia, String discapacidad,
                         String hermanos, String error) {
        SalidaGrabada salida = ejecutar(nota, renta, distancia, discapacidad, hermanos, "salir");

        assertEquals(List.of(error), salida.errores, caso);
        assertEquals("Hasta pronto.", salida.lineas.get(salida.lineas.size() - 1), caso);
    }

    @Test
    @DisplayName("catch DatosEstudianteInvalidosException: una nota de 11 da error y el programa sigue")
    void datoFueraDeRango() {
        SalidaGrabada salida = ejecutar("11", "0", "0", "0", "0", "salir");

        assertEquals(List.of("La nota media tiene que estar entre 0 y 10 (se ha recibido 11)"), salida.errores);
    }

    @Test
    @DisplayName("catch FinDeEntradaException: si la entrada se acaba sin «salir», el programa termina bien")
    void finDeEntrada() {
        SalidaGrabada salida = ejecutar("8,50", "0");

        assertEquals(List.of("", "Hasta pronto."), salida.lineas.subList(salida.lineas.size() - 2,
                salida.lineas.size()));
        assertTrue(salida.errores.isEmpty());
    }

    @Test
    @DisplayName("procesarEstudiante devuelve false con «salir» y true con un estudiante")
    void procesarEstudianteDevuelveSiSigue() throws FinDeEntradaException {
        SalidaGrabada salida = new SalidaGrabada();
        AplicacionBecas aplicacion = new AplicacionBecas(
                new EntradaPreparada("5,00", "14999,99", "0", "0", "3", "salir"), salida,
                new AsignadorBecaPorReglas(), new ConversorNumeros());

        assertTrue(aplicacion.procesarEstudiante());
        assertFalse(aplicacion.procesarEstudiante());
        assertEquals(List.of("Beca asignada: Beca de Familia Numerosa (Exención total de tasas)"), salida.lineas);
    }

    @ParameterizedTest(name = "{0} nula")
    @DisplayName("El constructor no admite dependencias nulas")
    @ValueSource(strings = {"entrada", "salida", "asignador", "conversor"})
    void dependenciasObligatorias(String nula) {
        EntradaDatos entrada = "entrada".equals(nula) ? null : new EntradaPreparada();
        SalidaDatos salida = "salida".equals(nula) ? null : new SalidaGrabada();
        AsignadorBecaPorReglas asignador = "asignador".equals(nula) ? null : new AsignadorBecaPorReglas();
        ConversorNumeros conversor = "conversor".equals(nula) ? null : new ConversorNumeros();

        // Objects.requireNonNull sin mensaje: solo se comprueba el tipo de la excepción.
        assertThrows(NullPointerException.class, () -> new AplicacionBecas(entrada, salida, asignador, conversor));
    }
}
