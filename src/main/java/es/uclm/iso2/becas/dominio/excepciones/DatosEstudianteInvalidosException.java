package es.uclm.iso2.becas.dominio.excepciones;

/**
 * Algún dato del estudiante está fuera de su rango válido (ver la sección «Decisiones» del README).
 *
 * <p>Es comprobada (<em>checked</em>) para obligar a quien crea un {@code Estudiante} a tratarla.</p>
 */
public class DatosEstudianteInvalidosException extends Exception {

    private static final long serialVersionUID = 1L;

    private final String campo;

    /**
     * @param campo   dato que no es válido (p. ej., "notaMedia")
     * @param mensaje explicación para el usuario
     */
    public DatosEstudianteInvalidosException(String campo, String mensaje) {
        super(mensaje);
        this.campo = campo;
    }

    /**
     * @return nombre del dato que no es válido
     */
    public String getCampo() {
        return campo;
    }
}
