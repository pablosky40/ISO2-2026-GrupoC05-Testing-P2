package es.uclm.iso2.becas.dominio;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Reglas de las cuatro becas del enunciado (ET.02.03). Es el <strong>método que hay que probar</strong>.
 *
 * <p>Si un estudiante cumple varias becas, se devuelve la de mayor prestación, en este orden:
 * Excelencia, Residencia, Inclusión y Familia numerosa (decisión 1 del README). Los límites
 * estrictos e inclusivos son los del enunciado (decisión 3) y la nota de Residencia se toma como
 * 6,5 ≤ nota &lt; 8,5 (decisión 2).</p>
 */
public class AsignadorBecaPorReglas implements AsignadorBeca {

    static final BigDecimal NOTA_EXCELENCIA = new BigDecimal("8.5");
    static final BigDecimal RENTA_MAXIMA_EXCELENCIA = new BigDecimal("30000");

    static final BigDecimal NOTA_MINIMA_RESIDENCIA = new BigDecimal("6.5");
    static final BigDecimal RENTA_MAXIMA_RESIDENCIA = new BigDecimal("20000");
    static final BigDecimal DISTANCIA_MINIMA_RESIDENCIA = new BigDecimal("50");

    static final BigDecimal NOTA_APROBADO = new BigDecimal("5.0");
    static final int GRADO_DISCAPACIDAD_MINIMO = 33;

    static final BigDecimal RENTA_MAXIMA_FAMILIA_NUMEROSA = new BigDecimal("15000");
    static final int HERMANOS_MINIMOS_FAMILIA_NUMEROSA = 3;

    @Override
    public TipoBeca asignarBeca(Estudiante estudiante) {
        Objects.requireNonNull(estudiante, "El estudiante no puede ser nulo");
        if (cumpleExcelencia(estudiante)) {
            return TipoBeca.EXCELENCIA;
        }
        if (cumpleResidencia(estudiante)) {
            return TipoBeca.RESIDENCIA;
        }
        if (cumpleInclusion(estudiante)) {
            return TipoBeca.INCLUSION;
        }
        if (cumpleFamiliaNumerosa(estudiante)) {
            return TipoBeca.FAMILIA_NUMEROSA;
        }
        return TipoBeca.NINGUNA;
    }

    /** Nota ≥ 8,5 y renta &lt; 30.000 €. */
    boolean cumpleExcelencia(Estudiante e) {
        return e.getNotaMedia().compareTo(NOTA_EXCELENCIA) >= 0
                && e.getRentaFamiliar().compareTo(RENTA_MAXIMA_EXCELENCIA) < 0;
    }

    /** 6,5 ≤ nota &lt; 8,5, renta &lt; 20.000 € y distancia &gt; 50 km. */
    boolean cumpleResidencia(Estudiante e) {
        return e.getNotaMedia().compareTo(NOTA_MINIMA_RESIDENCIA) >= 0
                && e.getNotaMedia().compareTo(NOTA_EXCELENCIA) < 0
                && e.getRentaFamiliar().compareTo(RENTA_MAXIMA_RESIDENCIA) < 0
                && e.getDistanciaKm().compareTo(DISTANCIA_MINIMA_RESIDENCIA) > 0;
    }

    /** Discapacidad ≥ 33 % y nota ≥ 5,0. */
    boolean cumpleInclusion(Estudiante e) {
        return e.getGradoDiscapacidad() >= GRADO_DISCAPACIDAD_MINIMO
                && e.getNotaMedia().compareTo(NOTA_APROBADO) >= 0;
    }

    /** Nota ≥ 5,0, renta &lt; 15.000 € y 3 o más hermanos. */
    boolean cumpleFamiliaNumerosa(Estudiante e) {
        return e.getNotaMedia().compareTo(NOTA_APROBADO) >= 0
                && e.getRentaFamiliar().compareTo(RENTA_MAXIMA_FAMILIA_NUMEROSA) < 0
                && e.getNumeroHermanos() >= HERMANOS_MINIMOS_FAMILIA_NUMEROSA;
    }
}
