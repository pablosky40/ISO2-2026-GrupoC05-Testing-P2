package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

/**
 * Utilidades comunes a las clases de prueba del paso 3: convierten una fila de las tablas del
 * paso 2 (con decimales escritos con punto y la palabra {@code null}) en un {@link Estudiante} y
 * comprueban el resultado esperado.
 */
final class CasosBeca {

    private CasosBeca() {
    }

    /** Convierte el texto de una celda en {@code BigDecimal}; {@code null} se queda en {@code null}. */
    static BigDecimal decimal(String texto) {
        return texto == null ? null : new BigDecimal(texto);
    }

    /** Crea el estudiante de una fila de las tablas del paso 2. */
    static Estudiante estudiante(String nota, String renta, String distancia, int discapacidad, int hermanos)
            throws DatosEstudianteInvalidosException {
        return new Estudiante(decimal(nota), decimal(renta), decimal(distancia), discapacidad, hermanos);
    }

    /** Comprueba que una fila válida obtiene la beca esperada. */
    static void comprobarBeca(String id, String nota, String renta, String distancia, int discapacidad,
                              int hermanos, TipoBeca esperada) throws DatosEstudianteInvalidosException {
        Estudiante estudiante = estudiante(nota, renta, distancia, discapacidad, hermanos);

        TipoBeca obtenida = new AsignadorBecaPorReglas().asignarBeca(estudiante);

        assertEquals(esperada, obtenida, id);
    }

    /**
     * Comprueba que una fila con un dato inválido lanza {@link DatosEstudianteInvalidosException} con
     * el campo y el mensaje esperados.
     */
    static void comprobarDatoInvalido(String id, String nota, String renta, String distancia, int discapacidad,
                                      int hermanos, String campo, String mensaje) {
        BigDecimal notaMedia = decimal(nota);
        BigDecimal rentaFamiliar = decimal(renta);
        BigDecimal distanciaKm = decimal(distancia);

        DatosEstudianteInvalidosException e = assertThrows(DatosEstudianteInvalidosException.class,
                () -> new Estudiante(notaMedia, rentaFamiliar, distanciaKm, discapacidad, hermanos), id);

        assertEquals(campo, e.getCampo(), id);
        assertEquals(mensaje, e.getMessage(), id);
    }

    /** Comprueba que {@code asignarBeca(null)} lanza {@link NullPointerException} con su mensaje. */
    static void comprobarEstudianteNulo(String id) {
        AsignadorBecaPorReglas asignador = new AsignadorBecaPorReglas();

        NullPointerException e = assertThrows(NullPointerException.class, () -> asignador.asignarBeca(null), id);

        assertEquals("El estudiante no puede ser nulo", e.getMessage(), id);
    }
}
