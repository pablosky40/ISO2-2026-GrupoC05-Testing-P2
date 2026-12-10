package es.uclm.iso2.becas.presentacion;

/**
 * El texto escrito por el usuario no es un número con el formato esperado.
 */
public class FormatoNumeroInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    private final String campo;

    /**
     * @param campo nombre del dato que se estaba leyendo (p. ej., "nota media")
     * @param texto texto que escribió el usuario
     */
    public FormatoNumeroInvalidoException(String campo, String texto) {
        super("«" + texto + "» no es un valor válido para " + campo);
        this.campo = campo;
    }

    /**
     * @return nombre del dato que no se pudo convertir
     */
    public String getCampo() {
        return campo;
    }
}
