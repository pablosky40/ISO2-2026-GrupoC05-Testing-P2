package es.uclm.iso2.becas.dominio;

/**
 * Reglas de las cuatro becas del enunciado (ET.02.03). Es el <strong>método que hay que probar</strong>.
 */
public class AsignadorBecaPorReglas implements AsignadorBeca {

    @Override
    public TipoBeca asignarBeca(Estudiante estudiante) {
        // PENDIENTE (Pablo M., dominio): reglas de Excelencia, Residencia, Familia numerosa e Inclusión,
        // con la prioridad y los límites de la sección «Decisiones» del README.
        throw new UnsupportedOperationException("Reglas de las becas pendientes de implementar (paso 1, Pablo M.)");
    }
}
