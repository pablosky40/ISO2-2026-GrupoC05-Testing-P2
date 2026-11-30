# ISO2-2026-GrupoC05-Testing-P2 — Tipo de beca

Problema 2 (ET.02.03): decidir la beca más adecuada para un estudiante universitario a partir de su nota media, renta familiar, distancia al campus, grado de discapacidad y número de hermanos.

| Beca | Condiciones | Qué concede |
|------|-------------|-------------|
| Excelencia | Nota ≥ 8,5 y renta < 30.000 € | Exención total y 1.000 € |
| Residencia | Nota entre 6,5 y 8,4, renta < 20.000 € y distancia > 50 km | Exención total y ayuda de alojamiento |
| Familia numerosa | Nota ≥ 5,0, renta < 15.000 € y 3 o más hermanos | Exención total |
| Inclusión | Discapacidad ≥ 33 % y nota ≥ 5,0 | Exención total y apoyo tecnológico |

## Reparto

| Paso | Qué | Quién |
|------|-----|-------|
| 1 | Implementación del programa | Pablo Menchén y Pablo Santillana |
| 2 | Diseño de los casos de prueba (ejercicio teórico) | Diego y Ángel |
| 3 | Pruebas JUnit + Surefire + JaCoCo (rama `hotfix`) | Óscar y Carla |

## Enlaces

- [README](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2#readme): compilación, ejecución, clase y método que hay que probar, y decisiones de diseño.
- [Enunciado (PDF)](https://github.com/pablosky40/ISO2-2026-GrupoC05-Testing-P2/blob/develop/docs/Enunciado_T2_ESP_2026-27v1.1.pdf)
- [Informes de pruebas](Informes-de-pruebas)
- Versión publicada: `v1.0.0` *(pendiente)*

## Qué hay que probar

`es.uclm.iso2.becas.dominio.AsignadorBecaPorReglas#asignarBeca(Estudiante estudiante)` y el constructor de `es.uclm.iso2.becas.dominio.Estudiante`.
