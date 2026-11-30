package es.uclm.iso2.becas.aplicacion;

import es.uclm.iso2.becas.dominio.AsignadorBeca;
import es.uclm.iso2.becas.dominio.Estudiante;
import es.uclm.iso2.becas.dominio.TipoBeca;
import es.uclm.iso2.becas.dominio.excepciones.DatosEstudianteInvalidosException;
import es.uclm.iso2.becas.presentacion.ConversorNumeros;
import es.uclm.iso2.becas.presentacion.EntradaDatos;
import es.uclm.iso2.becas.presentacion.FinDeEntradaException;
import es.uclm.iso2.becas.presentacion.FormatoNumeroInvalidoException;
import es.uclm.iso2.becas.presentacion.SalidaDatos;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Aplicación de consola: pide los datos de un estudiante, muestra la beca que le corresponde y
 * repite hasta que el usuario escribe {@value #ORDEN_SALIR}.
 *
 * <p>Solo depende de interfaces ({@link EntradaDatos}, {@link SalidaDatos} y {@link AsignadorBeca}),
 * así que se puede probar con dobles sin teclado ni pantalla.</p>
 */
public class AplicacionBecas {

    /** Palabra que termina la aplicación (sin distinguir mayúsculas). */
    public static final String ORDEN_SALIR = "salir";

    private final EntradaDatos entrada;
    private final SalidaDatos salida;
    private final AsignadorBeca asignador;
    private final ConversorNumeros conversor;

    /**
     * @param entrada   de dónde se leen los datos
     * @param salida    dónde se escriben los mensajes
     * @param asignador reglas de las becas
     * @param conversor conversión de texto a números
     */
    public AplicacionBecas(EntradaDatos entrada, SalidaDatos salida, AsignadorBeca asignador,
                           ConversorNumeros conversor) {
        this.entrada = Objects.requireNonNull(entrada);
        this.salida = Objects.requireNonNull(salida);
        this.asignador = Objects.requireNonNull(asignador);
        this.conversor = Objects.requireNonNull(conversor);
    }

    /**
     * Ejecuta la aplicación hasta que el usuario escribe {@value #ORDEN_SALIR} o se acaba la entrada.
     */
    public void ejecutar() {
        salida.escribirLinea("=== Asignación de becas universitarias ===");
        salida.escribirLinea("Decimales con coma o punto (8,45). Escriba '" + ORDEN_SALIR
                + "' en la nota media para terminar.");
        try {
            boolean continuar = true;
            while (continuar) {
                continuar = procesarEstudiante();
            }
        } catch (FinDeEntradaException e) {
            salida.escribirLinea("");
        }
        salida.escribirLinea("Hasta pronto.");
    }

    /**
     * Pide los datos de un estudiante y muestra su beca.
     *
     * @return {@code false} si el usuario pidió salir; {@code true} en otro caso
     * @throws FinDeEntradaException si se acaba la entrada
     */
    boolean procesarEstudiante() throws FinDeEntradaException {
        String textoNota = pedir("Nota media (0 a 10): ");
        if (ORDEN_SALIR.equalsIgnoreCase(textoNota)) {
            return false;
        }
        String textoRenta = pedir("Renta familiar anual (€): ");
        String textoDistancia = pedir("Distancia del domicilio al campus (km): ");
        String textoDiscapacidad = pedir("Grado de discapacidad (%, 0 si no tiene): ");
        String textoHermanos = pedir("Número de hermanos: ");
        try {
            BigDecimal nota = conversor.aDecimal("la nota media", textoNota);
            BigDecimal renta = conversor.aDecimal("la renta familiar", textoRenta);
            BigDecimal distancia = conversor.aDecimal("la distancia", textoDistancia);
            int discapacidad = conversor.aEntero("el grado de discapacidad", textoDiscapacidad);
            int hermanos = conversor.aEntero("el número de hermanos", textoHermanos);
            Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
            TipoBeca beca = asignador.asignarBeca(estudiante);
            salida.escribirLinea("Beca asignada: " + beca.getNombre() + " (" + beca.getPrestacion() + ")");
        } catch (FormatoNumeroInvalidoException | DatosEstudianteInvalidosException e) {
            salida.escribirError(e.getMessage());
        }
        return true;
    }

    private String pedir(String mensaje) throws FinDeEntradaException {
        salida.escribir(mensaje);
        return entrada.leerLinea();
    }
}
