# Informes de pruebas — Problema 2 (Tipo de beca)

- **Paso 3 (implementación de las pruebas):** Pareja 1 — Óscar y Carla.
- **Diseño de los casos (paso 2):** Pareja 3 — Diego y Ángel: [`ISO2-2026-GrupoC05-Testing-P2.pdf`](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/ISO2-2026-GrupoC05-Testing-P2.pdf).
- **Rama de pruebas:** `hotfix/paso3-pruebas`, creada desde `main` (versión `1.0.0` del `pom.xml`). Sube la versión a `1.0.1` y se integra en `main` (PR [#4](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/4)) y en `develop` (PR [#5](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/5)) siguiendo git flow. Commit de las pruebas: `a4d5e01`; las correcciones de la revisión de Óscar van en un segundo commit de la misma rama.
- **Integración continua:** GitHub Actions (`mvn -B verify`, JDK 21) termina en ✅ *success* en la rama y en los dos PR.
- **Fecha de ejecución:** 12/12/2026, con JDK 21.0.4 (Temurin) y Maven 3.9.16.

---

## 1. Resumen

| | Resultado |
|---|---|
| Pruebas ejecutadas (Surefire) | **203** |
| Fallos / errores / omitidas | **0 / 0 / 0** |
| Cobertura de instrucciones (JaCoCo) | **100 %** (640/640) |
| Cobertura de ramas | **100 %** (66/66) |
| Cobertura de líneas | **100 %** (159/159). Mínimo exigido: 80 % |
| Cobertura de métodos | **100 %** (40/40) |

Los dos métodos que hay que probar (`AsignadorBecaPorReglas#asignarBeca` y el constructor de `Estudiante`) tienen el 100 % de instrucciones, ramas y líneas.

## 2. Cómo reproducirlo

```bash
mvn clean verify                    # ejecuta las pruebas y falla si la cobertura de líneas baja del 80 %
mvn clean install site site:stage   # además genera los informes HTML (abrir target/staging/index.html)
```

- Surefire: `target/surefire-reports/` (y `target/site/surefire.html` con `site`; `target/staging/surefire.html` con `site:stage`).
- JaCoCo: `target/site/jacoco/index.html` (y `target/site/jacoco/jacoco.csv`).
- La integración continua (GitHub Actions, `mvn -B verify`) publica los dos informes como artefacto `informes` de cada ejecución.

## 3. Clases de prueba implementadas (JUnit 5)

Lo que pide el enunciado (número máximo de casos, Each Use, pairwise y cobertura de decisiones) son los apartados 5 a 8 del documento del paso 2. El apartado 5 solo calcula el número máximo de casos (50.400) y no tiene casos que programar, así que se programan el 6 (Each Use), el 7 (pairwise) y el 8 (cobertura de decisiones, con las decisiones de la consola del 8.3). El conjunto MC/DC del apartado 9 es un extra del documento y también lo hemos programado, porque el apartado 10.2 recomienda Each Use y MC/DC. Cada caso lleva su identificador del documento (EU-xx, PW-xx, CD-xx, MC-xx) en el nombre de la prueba. Las pruebas están en `src/test/java/es/uclm/iso2/becas/`.

| Clase de prueba | Criterio / apartado del paso 2 | Casos |
|---|---|---:|
| `dominio.AsignadorBecaEachUseTest` | Apartado 6, *Each Use*: EU-01 a EU-22 | 22 |
| `dominio.AsignadorBecaMcdcTest` | Apartado 9.3, MC/DC (conjunto final): MC-01 a MC-21 + CD-01, CD-03 a CD-07, CD-09 y CD-10 | 29 |
| `dominio.AsignadorBecaDecisionesTest` | Apartado 8.2, cobertura de decisiones: CD-01 a CD-15 | 15 |
| `dominio.AsignadorBecaPairwiseTest` | Apartado 7, *pairwise*: PW-01 a PW-80 + 12 casos inválidos (EU-01 a EU-11 y EU-22) + comprobación de los 344 pares | 93 |
| `dominio.EstudianteTest` | Apartado 2, unidad `Estudiante`: getters, valores válidos extremos y 8,500; nombre y prestación de las 5 becas de `TipoBeca` | 9 |
| `aplicacion.AplicacionBecasTest` | Apartado 8.3, decisiones de la consola A1 a A4 y los `catch` de `FinDeEntradaException` y `DatosEstudianteInvalidosException`, con dobles de `EntradaDatos` y `SalidaDatos`; constructor con cada dependencia nula | 15 |
| `presentacion.ConversorNumerosTest` | Complementarias (A3 y A4): coma o punto decimal, texto vacío, nulo o que no es un número | 16 |
| `presentacion.ConsolaTest` | Complementarias: `LectorTeclado` (fin de entrada y error de lectura) y `EscritorPantalla` | 3 |
| `MainTest` | Complementaria: arranque con `System.in` y `System.out` simulados | 1 |
| **Total** | | **203** |

Cómo están hechas:

- Los casos de cada tabla del documento son una prueba parametrizada (`@ParameterizedTest` con `@CsvSource`), con una fila por caso. Los 80 casos válidos del pairwise están en `src/test/resources/pairwise-validos.csv` (`@CsvFileSource`).
- En los casos con un dato inválido se usa `assertThrows` solo con la línea que lanza la excepción, y después se comprueba el campo (`getCampo()`) y el mensaje completo de `DatosEstudianteInvalidosException`. En el estudiante nulo se comprueba el mensaje de la `NullPointerException`. Cada `assertThrows` va en su propia ejecución: cuando hay varios casos (los textos nulos del conversor o las cuatro dependencias nulas del constructor de la consola) la prueba es parametrizada. En el conversor también se comprueba el campo (`getCampo()`); en el constructor de la consola solo el tipo, porque `Objects.requireNonNull` se llama sin mensaje.
- Los resultados esperados son los del documento del paso 2 sin cambiar ninguno. Las 203 pruebas pasan, así que el código de la versión `1.0.0` hace lo que dice el diseño.
- `AsignadorBecaPairwiseTest` también comprueba que los 80 casos válidos cubren los 344 pares de valores que indica el apartado 7.1. Si alguien cambia el fichero CSV y deja un par sin cubrir, la prueba falla.
- Ninguna prueba depende del orden de ejecución ni de otra prueba. `MainTest` deja `System.in` y `System.out` como estaban al acabar.

## 4. Resultados de ejecución (Maven Surefire)

Comando ejecutado: `mvn clean verify`

| Suite (`es.uclm.iso2.becas.*`) | Pruebas | Fallos | Errores | Omitidas |
|---|---:|---:|---:|---:|
| `dominio.AsignadorBecaEachUseTest` | 22 | 0 | 0 | 0 |
| `dominio.AsignadorBecaMcdcTest` | 29 | 0 | 0 | 0 |
| `dominio.AsignadorBecaDecisionesTest` | 15 | 0 | 0 | 0 |
| `dominio.AsignadorBecaPairwiseTest` | 93 | 0 | 0 | 0 |
| `dominio.EstudianteTest` | 9 | 0 | 0 | 0 |
| `aplicacion.AplicacionBecasTest` | 15 | 0 | 0 | 0 |
| `presentacion.ConversorNumerosTest` | 16 | 0 | 0 | 0 |
| `presentacion.ConsolaTest` | 3 | 0 | 0 | 0 |
| `MainTest` | 1 | 0 | 0 | 0 |
| **Total** | **203** | **0** | **0** | **0** |

Resultado: `BUILD SUCCESS` y `All coverage checks have been met.`

Captura del informe de Surefire (`mvn clean install site site:stage`, página `target/staging/surefire.html`):

![Informe de Surefire del P2](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/images/p2-surefire.png)

## 5. Resultados de cobertura (JaCoCo)

| Clase | Instrucciones | Ramas | Líneas | Métodos |
|---|---:|---:|---:|---:|
| `dominio.AsignadorBecaPorReglas` | 138/138 | 30/30 | 29/29 | 7/7 |
| `dominio.Estudiante` | 129/129 | 18/18 | 35/35 | 9/9 |
| `dominio.TipoBeca` | 60/60 | — | 12/12 | 4/4 |
| `dominio.excepciones.DatosEstudianteInvalidosException` | 10/10 | — | 4/4 | 2/2 |
| `aplicacion.AplicacionBecas` | 145/145 | 4/4 | 37/37 | 4/4 |
| `presentacion.ConversorNumeros` | 60/60 | 12/12 | 11/11 | 3/3 |
| `presentacion.LectorTeclado` | 33/33 | 2/2 | 10/10 | 2/2 |
| `presentacion.EscritorPantalla` | 25/25 | — | 10/10 | 4/4 |
| `presentacion.FormatoNumeroInvalidoException` | 12/12 | — | 4/4 | 2/2 |
| `presentacion.FinDeEntradaException` | 9/9 | — | 4/4 | 2/2 |
| `Main` | 19/19 | — | 3/3 | 1/1 |
| **Total** | **640/640 (100 %)** | **66/66 (100 %)** | **159/159 (100 %)** | **40/40 (100 %)** |

Captura del informe HTML de JaCoCo (`target/staging/jacoco/index.html`), con los mismos valores que la tabla:

![Informe de JaCoCo del P2](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/images/p2-jacoco.png)

Conclusiones:

- **`asignarBeca` y el constructor de `Estudiante`** tienen todas sus ramas cubiertas (30 y 18). Lo hemos comprobado ejecutando solo `AsignadorBecaEachUseTest` y `AsignadorBecaMcdcTest` (los dos conjuntos que recomienda el paso 2): con ellos ya se llega al 100 % de líneas y ramas de estas dos clases. Pairwise y cobertura de decisiones repiten ramas, pero los hemos dejado porque son parte del diseño y comprueban más combinaciones.
- **La consola** también está al 100 % gracias a los dobles de `EntradaDatos` y `SalidaDatos` (apartado 8.3) y a las pruebas complementarias. Las hemos medido aparte: solo con las pruebas del paquete `dominio` la cobertura total del proyecto se queda en el 50,3 % de líneas (80/159) y el 72,7 % de ramas (48/66), por debajo del 80 % exigido, porque la consola tiene la mitad de las líneas.
- JaCoCo no mide la cobertura de condiciones (MC/DC). Que se cumple lo hemos comprobado con los pares de casos del apartado 9.2 del documento: cada par está en la misma prueba parametrizada y los dos dan el resultado esperado.

## 6. Decisiones tomadas en el paso 3

1. **Rama `hotfix/paso3-pruebas`** desde `main`, como pide el enunciado. La versión del `pom.xml` pasa de `1.0.0` a `1.0.1`, porque solo se añaden pruebas y no cambia el código del programa.
2. **`haltOnFailure` de JaCoCo a `true`** (decisión 9 del README): ahora que hay pruebas, `mvn verify` falla si la cobertura de líneas baja del 80 %. También se ha actualizado la decisión 9 del README.
3. **No se ha cambiado ningún resultado esperado del paso 2 ni ninguna clase de `src/main`.** No ha salido ningún fallo, así que no ha hecho falta abrir ninguna incidencia a la pareja del paso 1.
4. **Se programan todos los conjuntos del documento**, no solo los recomendados, para que cada tabla del PDF tenga su clase de prueba y se pueda seguir caso por caso.
5. **Se quita el `.gitkeep`** de `src/test/java/es/uclm/iso2/becas/`, porque la carpeta ya tiene las pruebas.
6. **Clase auxiliar `CasosBeca`** (solo en `src/test`): convierte una fila de las tablas en un `Estudiante` y hace las comprobaciones comunes, para no repetir el mismo código en cada clase de prueba.
7. **Ruta sin caracteres especiales:** si el proyecto está en una carpeta con caracteres como «º», el agente de JaCoCo no llega a escribir `target/jacoco.exec` y Maven se salta el informe y la comprobación (`Skipping JaCoCo execution due to missing execution data file`) sin dar error. Por eso hay que clonar el repositorio en una ruta sin esos caracteres. En GitHub Actions no pasa.
8. **Revisión de Óscar:** cada `assertThrows` va en su propia ejecución (se han parametrizado las pruebas del texto nulo del conversor y de las dependencias nulas del constructor de la consola) y la prueba de `TipoBeca` comprueba las cinco becas. Por eso hay 203 ejecuciones en vez de las 195 de la primera versión; los casos del paso 2 son los mismos.

## 7. Comprobación de que las pruebas detectan errores

Se han introducido a mano seis errores en el código, de uno en uno, se ha ejecutado `mvn test` y después se ha deshecho el cambio:

| Cambio introducido | ¿Lo detectan las pruebas? |
|---|---|
| Excelencia: nota `>= 8,5` → `> 8,5` | ✅ Fallan 17: EU-12, EU-21, MC-01, CD-11, PW-57 a PW-62, PW-65 a PW-70 y una prueba de la consola |
| Residencia: distancia `> 50` → `>= 50` | ✅ Fallan 4: MC-08, PW-34, PW-42 y PW-50 |
| Inclusión: discapacidad `>= 33` → `> 33` | ✅ Fallan 8: EU-15, MC-09, CD-13, PW-18, PW-24, PW-28, PW-31 y PW-37 |
| Familia numerosa: `&& hermanos >= 3` → `\|\| hermanos >= 3` | ✅ Fallan 20: EU-18, MC-13, MC-14, MC-15 y 16 casos del pairwise |
| `Estudiante`: se quita `stripTrailingZeros()` al contar los decimales de la nota | ✅ Fallan 10: EU-21, PW-65 a PW-72 y el 8,500 de `EstudianteTest` (rechaza 8,500 como si tuviera tres decimales) |
| `Estudiante`: discapacidad `> 100` → `>= 100` | ✅ Fallan 17: EU-17, EU-18, MC-21, 13 casos del pairwise y el límite 100 de `EstudianteTest` |

Las seis las detecta al menos un caso de los conjuntos que recomienda el paso 2 (Each Use o MC/DC). La de la distancia no la detecta Each Use (el valor 50 sale en EU-13 y EU-19, pero con una nota que no entra en la regla de Residencia); la detectan MC-08, que es el caso MC/DC de la condición `distancia > 50`, y el pairwise. No ha salido ningún mutante equivalente.
