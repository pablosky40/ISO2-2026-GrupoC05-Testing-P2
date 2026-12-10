package es.uclm.iso2.becas.dominio;

/**
 * Decide qué beca corresponde a un estudiante.
 *
 * <p>Es una interfaz para que las reglas se puedan cambiar sin tocar la consola (abierto/cerrado)
 * y para que la aplicación se pueda probar con un doble (inversión de dependencias).</p>
 */
public interface AsignadorBeca {

    /**
     * Devuelve la beca más adecuada para el estudiante.
     *
     * @param estudiante estudiante con datos ya validados (no nulo)
     * @return la beca asignada, o {@link TipoBeca#NINGUNA} si no cumple ninguna
     */
    TipoBeca asignarBeca(Estudiante estudiante);
}
