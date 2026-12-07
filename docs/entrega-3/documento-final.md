# Documento final consolidado – estructura

1. Portada e integrantes.
2. Introducción, objetivos y descripción de JG Repuestos.
3. Arquitectura y correcciones de las entregas 1–2.
4. Jenkins, GitHub Actions y CircleCI.
5. Publicación controlada en GHCR.
6. Comparación con mediciones reales.
7. Historial, problemas, responsabilidades y opiniones.
8. Conclusiones, referencias APA 7 y enlace de sustentación.

## Resultado de CircleCI

El pipeline 4 ([enlace real](https://app.circleci.com/pipelines/gh/JesusGalvis05/Repuestos_SAS/4/details?useNewPipelines=true)) fue disparado por push sobre `entrega-3`, commit
`64885fa6cc2f8bb136a37106c5cd5ac36b1a6ce8`. Ejecutó 32 pruebas sin omisiones,
construyó backend y PostgreSQL, aprobó health/ready, roundtrip de escritura y
lectura, conservó artefactos, limpió recursos y publicó las dos imágenes
privadas en GHCR. Duración total: 74 s.

El pipeline 3 se registra como fallo real de publicación; su causa queda
pendiente porque no fue identificada.

Las evidencias se enlazan desde `evidencias/` y desde
`docs/correcciones-entregas-1-2/`; no se duplican capturas originales.
