package es.uclm.iso2.becas.dominio;

import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;

import java.math.BigDecimal;

/**
 * Datos de un estudiante que se usan para decidir su beca.
 *
 * <p>Inmutable: los atributos son {@code private final} y el constructor los valida, de modo que
 * no puede existir un estudiante con datos fuera de rango.</p>
 */
public final class Estudiante {

    private final BigDecimal notaMedia;
    private final BigDecimal rentaFamiliar;
    private final BigDecimal distanciaKm;
    private final int gradoDiscapacidad;
    private final int numeroHermanos;

    /**
     * Crea un estudiante validando sus datos.
     *
     * @param notaMedia         nota media del expediente (0 a 10)
     * @param rentaFamiliar     renta familiar anual en euros (≥ 0)
     * @param distanciaKm       distancia del domicilio al campus en km (≥ 0)
     * @param gradoDiscapacidad grado de discapacidad acreditado en % (0 a 100)
     * @param numeroHermanos    número de hermanos del estudiante (≥ 0)
     * @throws DatosEstudianteInvalidosException si algún dato es nulo o está fuera de rango
     */
    public Estudiante(BigDecimal notaMedia, BigDecimal rentaFamiliar, BigDecimal distanciaKm,
                      int gradoDiscapacidad, int numeroHermanos) throws DatosEstudianteInvalidosException {
        // PENDIENTE (Pablo M., dominio): validar cada dato según la sección «Decisiones» del README
        // y lanzar DatosEstudianteInvalidosException con el campo que falla.
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaKm = distanciaKm;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numeroHermanos = numeroHermanos;
    }

    /** @return nota media */
    public BigDecimal getNotaMedia() {
        return notaMedia;
    }

    /** @return renta familiar en euros */
    public BigDecimal getRentaFamiliar() {
        return rentaFamiliar;
    }

    /** @return distancia al campus en km */
    public BigDecimal getDistanciaKm() {
        return distanciaKm;
    }

    /** @return grado de discapacidad en % */
    public int getGradoDiscapacidad() {
        return gradoDiscapacidad;
    }

    /** @return número de hermanos */
    public int getNumeroHermanos() {
        return numeroHermanos;
    }
}
