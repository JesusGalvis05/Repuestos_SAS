# Mediciones de integración continua

Las cifras siguientes provienen de ejecuciones reales. CircleCI corresponde al
pipeline 4 y al commit `64885fa6cc2f8bb136a37106c5cd5ac36b1a6ce8`.

| Herramienta | Ejecución | Commit | Pruebas | Build | Humo | Total | Caché | Enlace |
|---|---|---|---:|---:|---:|---:|---|---|
| Jenkins | `JG-Repuestos-auto` build 2 | `1f81eb6` | 32 | aprobado | aprobado | no conservado | no documentada | `docs/correcciones-entregas-1-2/evidencias/jenkins/JG-Repuestos-auto/2/` |
| GitHub Actions | CI - Entrega 2 | `83b1cb7` | 32 | aprobado | aprobado | no conservado | runner/cache de Actions | [run 47692044452](https://github.com/JesusGalvis05/Repuestos_SAS/actions/runs/47692044452) |
| CircleCI | pipeline 4 / `validar-contenedores` | `64885fa6cc2f8bb136a37106c5cd5ac36b1a6ce8` | 32 / 0 omitidas | 2 s | 11 s | 74 s | no declarado | [pipeline 4](https://app.circleci.com/pipelines/gh/JesusGalvis05/Repuestos_SAS/4/details?useNewPipelines=true) |

Desglose real de CircleCI: workflow 73 s, job 70 s, pruebas 44 s,
publicación GHCR 7 s y limpieza 1 s. El roundtrip PostgreSQL, health, ready,
artefactos y publicación de ambas imágenes fueron aprobados. El pipeline 3
falló durante publicación, pero no se conoce su causa y no se infiere.

Imágenes privadas publicadas:

- `ghcr.io/jesusgalvis05/jg-repuestos-api:64885fa6cc2f8bb136a37106c5cd5ac36b1a6ce8`
- `ghcr.io/jesusgalvis05/jg-repuestos-postgres:64885fa6cc2f8bb136a37106c5cd5ac36b1a6ce8`

La espera de Poll SCM se mide por separado de la duración del pipeline. Jenkins
y Actions tienen evidencias de éxito, pero no conservaron un desglose temporal
comparable al de CircleCI para este commit.
