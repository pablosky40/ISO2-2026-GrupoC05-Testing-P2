package es.uclm.iso2.becas.presentacion;

import java.math.BigDecimal;

/**
 * Convierte el texto que escribe el usuario en números.
 *
 * <p>Acepta la coma o el punto como separador decimal ({@code 8,45} o {@code 8.45}) y no admite
 * separadores de miles ni letras. Solo comprueba el <em>formato</em>; los rangos válidos de cada
 * dato los comprueba el dominio al crear el estudiante.</p>
 */
public class ConversorNumeros {

    /**
     * Convierte un texto en un número decimal.
     *
     * @param campo nombre del dato, para el mensaje de error
     * @param texto texto escrito por el usuario
     * @return el número
     * @throws FormatoNumeroInvalidoException si el texto está vacío o no es un número
     */
    public BigDecimal aDecimal(String campo, String texto) throws FormatoNumeroInvalidoException {
        if (texto == null || texto.isBlank()) {
            throw new FormatoNumeroInvalidoException(campo, texto == null ? "" : texto);
        }
        try {
            return new BigDecimal(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new FormatoNumeroInvalidoException(campo, texto);
        }
    }

    /**
     * Convierte un texto en un número entero.
     *
     * @param campo nombre del dato, para el mensaje de error
     * @param texto texto escrito por el usuario
     * @return el número
     * @throws FormatoNumeroInvalidoException si el texto está vacío o no es un número entero
     */
    public int aEntero(String campo, String texto) throws FormatoNumeroInvalidoException {
        if (texto == null || texto.isBlank()) {
            throw new FormatoNumeroInvalidoException(campo, texto == null ? "" : texto);
        }
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new FormatoNumeroInvalidoException(campo, texto);
        }
    }
}
