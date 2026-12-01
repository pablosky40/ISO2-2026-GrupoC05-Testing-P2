package es.uclm.iso2.becas;

import es.uclm.iso2.becas.aplicacion.AplicacionBecas;
import es.uclm.iso2.becas.dominio.AsignadorBecaPorReglas;
import es.uclm.iso2.becas.presentacion.ConversorNumeros;
import es.uclm.iso2.becas.presentacion.EscritorPantalla;
import es.uclm.iso2.becas.presentacion.LectorTeclado;

/**
 * Punto de entrada: solo monta las piezas y arranca la aplicación.
 */
public final class Main {

    private Main() {
    }

    /**
     * Arranca la aplicación de consola.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        new AplicacionBecas(
                new LectorTeclado(System.in),
                new EscritorPantalla(System.out),
                new AsignadorBecaPorReglas(),
                new ConversorNumeros()
        ).ejecutar();
    }
}
