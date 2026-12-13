# ISO2-2026-GrupoC05-Testing-P2 — Tipo de beca

Problema 2 (ET.02.03): decidir la beca más adecuada para un estudiante universitario a partir de su nota media, renta familiar, distancia al campus, grado de discapacidad y número de hermanos.

| Beca | Condiciones | Qué concede |
|------|-------------|-------------|
| Excelencia | Nota ≥ 8,5 y renta < 30.000 € | Exención total y 1.000 € |
| Residencia | Nota entre 6,5 y 8,4, renta < 20.000 € y distancia > 50 km | Exención total y ayuda de alojamiento |
| Familia numerosa | Nota ≥ 5,0, renta < 15.000 € y 3 o más hermanos | Exención total |
| Inclusión | Discapacidad ≥ 33 % y nota ≥ 5,0 | Exención total y apoyo tecnológico |

Si un estudiante cumple varias, se le da la de mayor prestación (Excelencia > Residencia > Inclusión > Familia numerosa). El resto de decisiones están en la sección «Decisiones» del [README](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2#readme).

## Reparto (Tabla 1 del enunciado)

| Paso | Qué | Pareja |
|------|-----|--------|
| 1 | Implementación del programa | Pareja 2 — Pablo Menchén y Pablo Santillana |
| 2 | Diseño de los casos de prueba (ejercicio teórico) | Pareja 3 — Diego y Ángel |
| 3 | Pruebas JUnit + Surefire + JaCoCo (rama `hotfix`) | Pareja 1 — Óscar y Carla |

## Estado de la entrega

| Paso | Entregable | Estado |
|------|------------|--------|
| 1 | Código Maven en `develop` → `main` (PR [#1](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/1), [#2](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/2) y [#3](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/3)) | ✅ Hecho |
| 2 | [`ISO2-2026-GrupoC05-Testing-P2.pdf`](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/ISO2-2026-GrupoC05-Testing-P2.pdf) (diseño de los casos de prueba) | ✅ Hecho |
| 3 | Pruebas JUnit en la rama `hotfix/paso3-pruebas` (versión `1.0.1`, PR [#4](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/4) y [#5](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/5)) y [Informes de pruebas](Informes-de-pruebas): 203 pruebas, 0 fallos, 100 % de cobertura | Hecho (Óscar y Carla; PR pendientes de fusionar) |

## Enlaces

- [README](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2#readme): compilación, ejecución, clase y método que hay que probar, y decisiones de diseño.
- [Enunciado (PDF)](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/blob/main/docs/Enunciado_T2_ESP_2026-27v1.1.pdf)
- [Diseño de los casos de prueba (paso 2, PDF)](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/ISO2-2026-GrupoC05-Testing-P2.pdf)
- [Informes de pruebas (paso 3)](Informes-de-pruebas)
- Wiki del repositorio principal del equipo: [Parte Testing](https://github.com/Diegoby35/ISO26-ISO2-C105/wiki/Parte-Testing)

## Ramas y versiones

- `main`: versiones publicadas. Versión **1.0.0** (`pom.xml` en `1.0.0`, PR #3); pasa a **1.0.1** cuando se fusione el PR [#4](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/pull/4) con las pruebas del paso 3.
- `develop`: integración del código.
- `feature/…`: cada cambio entra en `develop` mediante pull request.
- `hotfix/paso3-pruebas`: la ha usado la pareja del paso 3 para añadir las pruebas. Sale de `main` y se integra en `main` y en `develop` (git flow). Sube la versión a **1.0.1**.

## Qué hay que probar

`es.uclm.iso2.becas.dominio.AsignadorBecaPorReglas#asignarBeca(Estudiante estudiante)` y el constructor de `es.uclm.iso2.becas.dominio.Estudiante`.

## Diseño de los casos de prueba (paso 2)

Documento: [ISO2-2026-GrupoC05-Testing-P2.pdf](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/wiki/ISO2-2026-GrupoC05-Testing-P2.pdf) (Diego y Ángel).

Contenido: pseudocódigo, unidades de prueba, variables, valores de prueba (clases de equivalencia, valores límite y conjetura de errores), número máximo de casos (50.400), Each Use (22 casos), pairwise (92 casos), cobertura de decisiones (15 casos), MC/DC (29 casos) y comentario de resultados.

Para el paso 3 recomendamos programar **Each Use (EU-01 a EU-22)** y el **conjunto MC/DC (apartado 9.3)**: entre los dos cubren todas las ramas, todas las condiciones y todos los valores de prueba.

## Implementación de las pruebas (paso 3)

Hecho (Óscar y Carla) en la rama `hotfix/paso3-pruebas`: 203 pruebas JUnit (Each Use, MC/DC, cobertura de decisiones, pairwise y consola), todas en verde, con el 100 % de cobertura de instrucciones, ramas y líneas. Los resultados de Surefire y JaCoCo están en [Informes de pruebas](Informes-de-pruebas).
