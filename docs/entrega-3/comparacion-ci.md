# Comparación de herramientas

La comparación utiliza las ejecuciones reales disponibles. CircleCI tiene una
medición completa; Jenkins y Actions conservan resultado, pruebas y artefactos,
pero no un desglose equivalente para el mismo commit.

| Aspecto | Jenkins | GitHub Actions | CircleCI |
|---|---|---|---|
| Configuración | `Jenkinsfile`, JCasC y Compose | `.github/workflows/jenkins-parity.yml` | `.circleci/config.yml` |
| Ejecución | Equipo local/Docker Desktop | Runner hospedado Ubuntu | VM hospedada `ubuntu-2404` |
| Disparo | Poll SCM | push / pull request | push |
| Credenciales | IDs del almacén Jenkins | Secretos del repositorio/entorno | Variables protegidas del proyecto |
| Docker Compose | Directo en agente | Directo en runner | Directo en machine executor |
| Costos | Recursos locales | Cuota del repositorio/plan | Plan Free y créditos |
| Tiempos | Build automático aprobado; desglose en evidencias previas | Ejecuciones aprobadas; duración comparable no conservada | 74 s total, 70 s job, 44 s pruebas, 2 s build, 11 s humo, 7 s GHCR, 1 s limpieza |
| Ventaja | Control local y JCasC | Integración nativa con GitHub | Segundo proveedor administrado |
| Riesgo | Consume RAM local | Límites de minutos/runner | Créditos y configuración de integración |

CircleCI pipeline 4 fue disparado automáticamente por push, ejecutó el commit
`64885fa`, aprobó 32 pruebas y publicó las dos imágenes privadas en GHCR. El
pipeline 3 se conserva como fallo real de publicación, sin atribuirle una causa
no demostrada.
