# Historial de cambios

Este archivo resume cambios verificables del repositorio. La rama `entrega-3`
ya fue publicada y las etiquetas anotadas están disponibles en GitHub.

## [v1.2.0] – Entrega final – 2026-12-07

- Añadida configuración de CircleCI para ejecutar pruebas, construir las dos
  imágenes, realizar humo y conservar artefactos.
- Preparada la publicación condicionada de backend y PostgreSQL en GHCR, sin
  incluir tokens en el repositorio.
- CircleCI pipeline 4 validó 32 pruebas, construcción de las dos imágenes,
  humo, roundtrip, artefactos, limpieza y publicación privada en GHCR.
- Documentación de la comparación de herramientas, mediciones, problemas,
  responsabilidades y sustentación.

## [v1.1.1] – Correcciones de entregas 1 y 2 – 2026-12-06

- Verificada la persistencia de PostgreSQL, el roundtrip API–base de datos,
  Poll SCM, credenciales JCasC, construcción de ambas imágenes y 32 pruebas.
- Evidencias y correcciones: commit `83b1cb7` (`informe de verificaciones`) y
  commits relacionados visibles en el historial de Git.

## Versiones semánticas publicadas

- [`v1.0.0`](https://github.com/JesusGalvis05/Repuestos_SAS/tree/v1.0.0): primera entrega, Docker y Docker Compose. Commit `fbdb11a`.
- [`v1.1.0`](https://github.com/JesusGalvis05/Repuestos_SAS/tree/v1.1.0): segunda entrega, Jenkins y GitHub Actions. Commit `01158fc`.
- [`v1.1.1`](https://github.com/JesusGalvis05/Repuestos_SAS/tree/v1.1.1): correcciones de las entregas anteriores. Commit `83b1cb7`.
- [`v1.2.0`](https://github.com/JesusGalvis05/Repuestos_SAS/tree/v1.2.0): Entrega 3, CircleCI, comparación y publicación GHCR. Commit `a84ec0c`.

Comparaciones publicadas:

- [v1.0.0...v1.1.0](https://github.com/JesusGalvis05/Repuestos_SAS/compare/v1.0.0...v1.1.0)
- [v1.1.0...v1.1.1](https://github.com/JesusGalvis05/Repuestos_SAS/compare/v1.1.0...v1.1.1)
- [v1.1.1...v1.2.0](https://github.com/JesusGalvis05/Repuestos_SAS/compare/v1.1.1...v1.2.0)

## Primera y segunda entrega

Las fechas y cambios se obtuvieron del historial real con `git log --format=fuller`.
No se reescribió el historial ni se utilizaron etiquetas existentes previamente.
