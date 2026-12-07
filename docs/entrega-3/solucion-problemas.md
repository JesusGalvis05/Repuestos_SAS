# Problemas y soluciones

Se documentarán únicamente problemas respaldados por logs, commits o capturas.
Los cinco primeros ya tienen evidencia en las correcciones anteriores:

1. Consumo de memoria de Docker Desktop; mitigación mediante ejecuciones
   temporales y limpieza controlada.
2. Fallo intencional de la prueba de duración de token; corrección posterior
   comprobada en Jenkins y Actions.
3. Construcción incompleta de PostgreSQL; se añadió Dockerfile propio y
   comprobación de ambos IDs de imagen.
4. Falta de disparo automático; se configuró Poll SCM y se comprobó su causa
   `SCMTriggerCause`.
5. Unicode en consola Windows; se ajustó la salida del coordinador para UTF-8.

## Problemas encontrados en CircleCI

### 6. `resource_class: small` incompatible con `machine`

- **Síntoma:** el pipeline 1 no pudo iniciar el ejecutor.
- **Causa:** la clase `small` no estaba disponible para la imagen `machine`
  seleccionada.
- **Solución:** se cambió a `resource_class: medium` en el commit `371583b`.
- **Prevención:** validar la combinación de executor, imagen y clase en la
  referencia vigente de CircleCI antes de publicar la configuración.
- **Evidencia:** pipeline 1 y commit `371583b` en la rama `entrega-3`.
  La ejecución fallida está registrada en [CircleCI pipeline 2](https://app.circleci.com/pipelines/gh/JesusGalvis05/Repuestos_SAS/2/details?useNewPipelines=true).

### 7. `CI_RUN_ID` recibido literalmente

- **Síntoma:** el pipeline 2 pasó la verificación de herramientas, pero
  `ci_pipeline.py test` y `cleanup` terminaron con código 1.
- **Causa:** la interpolación de `CIRCLE_BUILD_NUM` dentro de `environment`
  no garantizaba expansión; el coordinador recibía un identificador con
  caracteres no permitidos y la validación fallaba antes de crear el entorno.
- **Solución:** se eliminó esa definición estática y se inicializa
  `CI_RUN_ID=circle-$CIRCLE_BUILD_NUM` mediante `BASH_ENV`, con validación y
  mensaje explícito. El coordinador ahora conserva también el mensaje de error
  en el reporte JSON.
- **Prevención:** inicializar variables derivadas en un paso de shell y
  comprobarlas antes de ejecutar las etapas.
- **Evidencia:** pipeline 2, [registro de pruebas](https://app.circleci.com/pipelines/gh/JesusGalvis05/Repuestos_SAS/2/workflows/d2743507-a2dc-4e89-b08d-f68c6fc5fc99/jobs/2/parallel-runs/0/steps/0-103)
  y configuración `.circleci/config.yml` de esta corrección. La ejecución
  corregida fue el [pipeline 4 exitoso](https://app.circleci.com/pipelines/gh/JesusGalvis05/Repuestos_SAS/4/details?useNewPipelines=true), con `CI_RUN_ID=circle-4`, 32 pruebas, humo, roundtrip, publicación y limpieza aprobados.

El pipeline 3 falló durante la publicación en GHCR. Se conserva como evidencia
de fallo, pero no se documenta una causa porque no fue identificada en los
registros disponibles.

Para cada caso completar síntoma, causa, solución, prevención, evidencia y
commit desde los archivos de `docs/correcciones-entregas-1-2/`.
