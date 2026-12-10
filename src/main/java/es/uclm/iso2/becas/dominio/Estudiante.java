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

    /** Nota media máxima. */
    public static final BigDecimal NOTA_MAXIMA = new BigDecimal("10");
    /** Número máximo de decimales de la nota media. */
    public static final int DECIMALES_NOTA = 2;
    /** Grado de discapacidad máximo (%). */
    public static final int GRADO_DISCAPACIDAD_MAXIMO = 100;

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
        validarNotaMedia(notaMedia);
        validarNoNegativo("rentaFamiliar", "La renta familiar", rentaFamiliar);
        validarNoNegativo("distanciaKm", "La distancia al campus", distanciaKm);
        if (gradoDiscapacidad < 0 || gradoDiscapacidad > GRADO_DISCAPACIDAD_MAXIMO) {
            throw new DatosEstudianteInvalidosException("gradoDiscapacidad",
                    "El grado de discapacidad tiene que estar entre 0 y 100 (se ha recibido " + gradoDiscapacidad + ")");
        }
        if (numeroHermanos < 0) {
            throw new DatosEstudianteInvalidosException("numeroHermanos",
                    "El número de hermanos no puede ser negativo (se ha recibido " + numeroHermanos + ")");
        }
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distanciaKm = distanciaKm;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.numeroHermanos = numeroHermanos;
    }

    private static void validarNotaMedia(BigDecimal notaMedia) throws DatosEstudianteInvalidosException {
        if (notaMedia == null) {
            throw new DatosEstudianteInvalidosException("notaMedia", "La nota media no puede estar vacía");
        }
        if (notaMedia.signum() < 0 || notaMedia.compareTo(NOTA_MAXIMA) > 0) {
            throw new DatosEstudianteInvalidosException("notaMedia",
                    "La nota media tiene que estar entre 0 y 10 (se ha recibido " + notaMedia.toPlainString() + ")");
        }
        if (notaMedia.stripTrailingZeros().scale() > DECIMALES_NOTA) {
            throw new DatosEstudianteInvalidosException("notaMedia",
                    "La nota media admite como máximo dos decimales (se ha recibido " + notaMedia.toPlainString() + ")");
        }
    }

    private static void validarNoNegativo(String campo, String descripcion, BigDecimal valor)
            throws DatosEstudianteInvalidosException {
        if (valor == null) {
            throw new DatosEstudianteInvalidosException(campo, descripcion + " no puede estar vacía");
        }
        if (valor.signum() < 0) {
            throw new DatosEstudianteInvalidosException(campo,
                    descripcion + " no puede ser negativa (se ha recibido " + valor.toPlainString() + ")");
        }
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
