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

Para cada caso completar síntoma, causa, solución, prevención, evidencia y
commit desde los archivos de `docs/correcciones-entregas-1-2/`.
