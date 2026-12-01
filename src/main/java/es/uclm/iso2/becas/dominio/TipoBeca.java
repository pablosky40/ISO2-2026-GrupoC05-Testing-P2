package es.uclm.iso2.becas.dominio;

/**
 * Tipos de beca del enunciado (ET.02.03) y lo que concede cada una.
 */
public enum TipoBeca {

    /** Nota media ≥ 8,5 y renta &lt; 30.000 €. */
    EXCELENCIA("Beca de Excelencia", "Exención total de tasas y dotación de 1.000 €"),

    /** Nota media entre 6,5 y 8,4, renta &lt; 20.000 € y distancia &gt; 50 km. */
    RESIDENCIA("Beca de Residencia", "Exención total de tasas y ayuda de alojamiento"),

    /** Nota media ≥ 5,0, renta &lt; 15.000 € y 3 o más hermanos. */
    FAMILIA_NUMEROSA("Beca de Familia Numerosa", "Exención total de tasas"),

    /** Discapacidad ≥ 33 % y nota media ≥ 5,0. */
    INCLUSION("Beca de Inclusión", "Exención total de tasas y dotación de apoyo tecnológico"),

    /** El estudiante no cumple los requisitos de ninguna beca. */
    NINGUNA("Sin beca", "No cumple los requisitos de ninguna beca");

    private final String nombre;
    private final String prestacion;

    TipoBeca(String nombre, String prestacion) {
        this.nombre = nombre;
        this.prestacion = prestacion;
    }

    /**
     * @return nombre de la beca tal como aparece en el enunciado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @return qué concede la beca
     */
    public String getPrestacion() {
        return prestacion;
    }
}
