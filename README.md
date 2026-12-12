# ISO2-2026-GrupoC05-Testing-P2

[![Maven CI](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/actions/workflows/maven.yml/badge.svg?branch=develop)](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/actions/workflows/maven.yml)

Problema 2 (ET.02.03) del segundo trabajo de Ingeniería del Software II (curso 2026-27):
**tipo de beca más adecuada para un estudiante universitario**, a partir de su nota media, renta familiar, distancia al campus, grado de discapacidad y número de hermanos.

- Enunciado: [`docs/Enunciado_T2_ESP_2026-27v1.1.pdf`](docs/Enunciado_T2_ESP_2026-27v1.1.pdf)
- Wiki del proyecto (informes de pruebas): [Wiki](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki)

## Reparto de trabajo

| Paso | Qué | Quién |
|------|-----|-------|
| 1 | Implementación del programa (este código) | **Pablo Menchén** (dominio: reglas de las becas, validaciones y excepciones) y **Pablo Santillana** (repositorio, proyecto Maven, integración continua, consola, README y wiki) |
| 2 | Diseño de los casos de prueba (ejercicio teórico) | Diego y Ángel |
| 3 | Implementación de las pruebas en JUnit, Surefire y JaCoCo (rama `hotfix`) | Óscar y Carla |

## Ramas

- `main`: versiones publicadas (etiqueta `v1.0.0`; la `1.0.1` añade las pruebas del paso 3).
- `develop`: integración del código.
- `feature/…`: cada cambio se hace en una rama `feature/…` y entra en `develop` mediante pull request.
- `hotfix/…`: la pareja del paso 3 añade las pruebas en `hotfix/paso3-pruebas`, que sale de `main` y se integra en `main` y en `develop`.

## Cómo se compila y se ejecuta

Requisitos: JDK 21 y Maven 3.9 o superior.

```bash
mvn clean verify
```

```bash
java -jar target/ISO2-2026-GrupoC05-Testing-P2-*.jar
```

Informes (Surefire, JaCoCo e información del proyecto):

```bash
mvn clean install site site:stage
```

y abrir `target/staging/index.html`.

Ejemplo de sesión:

```text
=== Asignación de becas universitarias ===
Decimales con coma o punto (8,45). Escriba 'salir' en la nota media para terminar.
Nota media (0 a 10): 8,7
Renta familiar anual (€): 25000
Distancia del domicilio al campus (km): 10
Grado de discapacidad (%, 0 si no tiene): 0
Número de hermanos: 1
Beca asignada: Beca de Excelencia (Exención total de tasas y dotación de 1.000 €)
Nota media (0 a 10): salir
Hasta pronto.
```

## Qué hay que probar

**Clase:** `es.uclm.iso2.becas.dominio.AsignadorBecaPorReglas`
**Método:** `TipoBeca asignarBeca(Estudiante estudiante)`

Los datos llegan validados dentro de un `Estudiante`, cuyo constructor es el otro punto que hay que probar:

**Constructor:** `Estudiante(BigDecimal notaMedia, BigDecimal rentaFamiliar, BigDecimal distanciaKm, int gradoDiscapacidad, int numeroHermanos) throws DatosEstudianteInvalidosException`

| Situación | Resultado |
|-----------|-----------|
| Algún dato nulo o fuera de rango (ver decisión 5) | `DatosEstudianteInvalidosException` (`getCampo()` indica el dato) |
| Cumple alguna beca | El `TipoBeca` correspondiente (con la prioridad de la decisión 1) |
| No cumple ninguna | `TipoBeca.NINGUNA` |

### Estructura

```
es.uclm.iso2.becas
├── Main                                  monta las piezas y arranca
├── dominio                               lógica de negocio (no conoce la consola)
│   ├── Estudiante                        datos validados en el constructor (private final)
│   ├── TipoBeca                          las cuatro becas del enunciado y NINGUNA
│   ├── AsignadorBeca                     interfaz
│   ├── AsignadorBecaPorReglas            ← método a probar
│   └── excepciones
│       └── DatosEstudianteInvalidosException   (checked)
├── presentacion                          consola
│   ├── EntradaDatos / LectorTeclado      leer de teclado
│   ├── SalidaDatos / EscritorPantalla    escribir en pantalla
│   ├── ConversorNumeros                  texto → número (coma o punto decimal)
│   ├── FormatoNumeroInvalidoException
│   └── FinDeEntradaException
└── aplicacion
    └── AplicacionBecas                   bucle de consola
```

Principios SOLID aplicados:

- **Responsabilidad única:** el estudiante valida sus datos, el asignador decide la beca, la consola lee y escribe, el conversor traduce texto a números y `Main` solo monta las piezas.
- **Abierto/cerrado y Liskov:** para cambiar las reglas basta con otra implementación de `AsignadorBeca`, sin tocar la consola.
- **Segregación de interfaces:** las interfaces de entrada y de salida están separadas.
- **Inversión de dependencias:** `AplicacionBecas` depende de interfaces y recibe todo por el constructor, así que se le pueden pasar dobles de prueba.

## Decisiones

> Decisiones del paso 1 (Pablo Menchén y Pablo Santillana). Son las que sigue el código de la `v1.0.0`; la pareja del paso 2 diseña los casos de prueba a partir de esta sección.

El enunciado dice que no debería haber ambigüedades y que, si las hay, se escriban las suposiciones. Estas son las que hemos encontrado y lo que se ha decidido:

1. **Solapamientos: se devuelve una sola beca, la de mayor prestación.** Un estudiante puede cumplir varias (por ejemplo, Excelencia e Inclusión, o Residencia y Familia numerosa). Se comprueba en este orden y se devuelve la primera que cumple:
   1. Excelencia (exención y 1.000 €),
   2. Residencia (exención y ayuda de alojamiento),
   3. Inclusión (exención y apoyo tecnológico),
   4. Familia numerosa (solo exención).

   Así el resultado es único y siempre el más favorable para el estudiante.
2. **Hueco entre 8,4 y 8,5:** la nota de Residencia se interpreta como **6,5 ≤ nota < 8,5**, de modo que una nota de 8,45 no se queda sin beca por estar entre los dos tramos. La nota se trabaja con dos decimales como máximo.
3. **Límites estrictos e inclusivos**, tal como los escribe el enunciado:
   - «mayor o igual a» e «igual o superior a» son `≥`: nota ≥ 8,5; nota ≥ 5,0; discapacidad ≥ 33 %; hermanos ≥ 3.
   - «menor a» e «inferior a» son `<`: renta < 30.000 €, < 20.000 € y < 15.000 €.
   - «supera» es `>`: distancia > 50 km.
4. **Ninguna beca:** no es un error; se devuelve `TipoBeca.NINGUNA`.
5. **Datos válidos** (si no, `DatosEstudianteInvalidosException` con el campo que falla):
   - nota media entre 0 y 10, con dos decimales como máximo;
   - renta familiar ≥ 0 €;
   - distancia ≥ 0 km;
   - grado de discapacidad entero entre 0 y 100;
   - número de hermanos entero ≥ 0 (hermanos del estudiante, sin contarle a él);
   - ningún dato puede ser nulo.
6. **Tipos numéricos:** nota, renta y distancia son `BigDecimal` para comparar los límites exactos (8,5, 30.000…) sin los errores de redondeo de `double`; discapacidad y hermanos son enteros.
7. **Excepciones propias y comprobadas:** `DatosEstudianteInvalidosException` para el dominio. En la consola, también se usan excepciones para controlar el flujo: número con formato incorrecto (`FormatoNumeroInvalidoException`) y fin de la entrada (`FinDeEntradaException`).
8. **Formato en consola:** se acepta coma o punto decimal (`8,45` o `8.45`) y no se admiten separadores de miles. `salir` en la nota media termina la aplicación.
9. **Pruebas:** este paso no incluye pruebas (las diseñan y programan otras parejas). Por eso la regla de JaCoCo del 80 % de líneas está con `haltOnFailure=false`. Óscar y Carla la pondrán a `true` en el paso 3.
   - **Actualización del paso 3 (`1.0.1`):** ya hay 195 pruebas JUnit en `src/test/java` (Each Use, pairwise, cobertura de decisiones y MC/DC del documento del paso 2, más la consola) y la regla está con `haltOnFailure=true`: `mvn verify` falla si la cobertura de líneas baja del 80 %. Los resultados están en la página [Informes de pruebas](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/Informes-de-pruebas) de la wiki.
