# Historial de cambios

Este archivo resume cambios verificables del repositorio. La rama `entrega-3`
ya fue publicada; no se han creado ni publicado etiquetas semánticas todavía.

## [Sin publicar] – Entrega final en preparación

- Añadida configuración de CircleCI para ejecutar pruebas, construir las dos
  imágenes, realizar humo y conservar artefactos.
- Preparada la publicación condicionada de backend y PostgreSQL en GHCR, sin
  incluir tokens en el repositorio.
- CircleCI pipeline 4 validó 32 pruebas, construcción de las dos imágenes,
  humo, roundtrip, artefactos, limpieza y publicación privada en GHCR.
- Documentación de la comparación de herramientas, mediciones, problemas,
  responsabilidades y sustentación.

## Correcciones de entregas 1 y 2 – 2026-12-06

- Verificada la persistencia de PostgreSQL, el roundtrip API–base de datos,
  Poll SCM, credenciales JCasC, construcción de ambas imágenes y 32 pruebas.
- Evidencias y correcciones: commit `83b1cb7` (`informe de verificaciones`) y
  commits relacionados visibles en el historial de Git.

## Versiones semánticas propuestas (pendientes de autorización)

- `v1.0.0`: primera entrega, Docker y Docker Compose.
- `v1.1.0`: segunda entrega, Jenkins y GitHub Actions.
- `v1.1.1`: correcciones de las entregas anteriores.
- `v1.2.0`: Entrega 3, CircleCI, comparación y publicación GHCR.

No existen etiquetas Git actualmente (`git tag --list` no devuelve resultados).
No se crearán ni publicarán hasta recibir autorización expresa.

## Primera y segunda entrega

Las fechas y commits concretos deben enlazarse desde el historial real con
`git log --format=fuller`. No se asignan versiones retrospectivas hasta revisar
si existen etiquetas publicadas.
