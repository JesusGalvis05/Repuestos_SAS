# Diagnóstico inicial

## Base encontrada

- Backend FastAPI, PostgreSQL y frontend React/TypeScript.
- Docker Compose con red, volumen y healthchecks.
- `scripts/ci_pipeline.py` concentra las etapas de pruebas, construcción,
  humo, roundtrip y limpieza.
- Jenkins usa JCasC, credencial `jg-github` y un job con Poll SCM que ya fue
  comprobado en la corrección anterior.
- GitHub Actions contiene `docker-ci.yml` y `jenkins-parity.yml`, ambos con
  eventos `push` y `pull_request`.
- No había `.circleci/config.yml` ni etiquetas Git al iniciar esta revisión;
  la configuración ya fue añadida en la rama `entrega-3`.

## Decisiones

Se reutiliza el coordinador existente para evitar duplicar reglas. CircleCI se
configura con executor `machine`, porque el flujo necesita Docker Compose,
volúmenes, red y dos imágenes. La publicación GHCR queda protegida por
variables del proyecto y por una condición de rama/tag.

## Limitaciones

No es posible afirmar que CircleCI o GHCR funcionan hasta conectar la cuenta,
ejecutar un pipeline real y consultar las imágenes. Tampoco se publicarán tags
sin autorización expresa.
