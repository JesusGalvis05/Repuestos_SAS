# Revisión de entregas 1 y 2

La revisión trabaja en `mejoras/entregas-1-2`, sin fusionar a `master`.
Las ejecuciones históricas de las entregas originales se conservan.

| Entrega | Observación | Estado inicial | Corrección y evidencia | Estado |
| --- | --- | --- | --- | --- |
| 1 | Versiones ambiguas | Node y Nginx tenían etiquetas variables | Etiquetas específicas; imágenes frontend e integrada construidas; registros `build-frontend-revision.txt` y `build-integrado-revision.txt` | Verificado |
| 1 | Comunicación | Existía `db` y roundtrip histórico | `evidencias/roundtrip.json`, `docker-network.txt` y `http.json` | Verificado el 6 de diciembre |
| 1 | Persistencia | Volumen existente | `evidencias/persistencia.json`: registro leído después de recrear y eliminado | Verificado |
| 1 | Secretos | `.env` ignorados | `evidencias/seguridad.json`: búsqueda de secretos locales y patrones conocidos en historia | Verificado con alcance limitado; no garantiza ausencia universal |
| 2 | Características Jenkins | Información dispersa | `jenkins.md`, plugins y `referencias.md` | Documentado; captura de todos los datos del equipo pendiente |
| 2 | Credenciales | JCasC creaba `jg-github` | Jenkins build 4 descargó el repositorio privado mediante ese ID | Verificado; captura de almacén pendiente |
| 2 | Inicio automático | Se ejecutaba manualmente | Poll SCM configurado en Job DSL | Implementado; disparo real pendiente |
| 2 | Construcción de dos imágenes | PostgreSQL descargado directamente | Dockerfile propio, imágenes etiquetadas e inspeccionadas; Jenkins 4 y Actions `47689492031` | Verificado |
| 2 | Pruebas, humo y limpieza | 32 pruebas históricas | Jenkins 4: 32 aprobadas; health, ready y roundtrip; limpieza | Verificado |
| 2 | Diagrama de CI | Evidencias anteriores incompletas | `flujo.mmd` y `arquitectura.mmd` | Implementado; exportación de imagen pendiente |

## Reproducción

Desde la raíz, con Docker Desktop activo: `python scripts/configure.py`, luego
`docker compose up --build -d --wait`. Para Jenkins: `python scripts/configure_jenkins.py`
y `docker compose --env-file jenkins/.env -f jenkins/compose.yaml up --build -d --wait`.
Las credenciales reales permanecen en archivos ignorados. Poll SCM requiere Jenkins,
Docker Desktop y acceso a GitHub activos.

Los registros de Jenkins 4 están en `evidencias/jenkins/4/`; los de Actions en
`evidencias/github-actions/47689492031/` y `47689492089/`. El archivo
`jenkins/4/build.json` conserva los identificadores de ambas imágenes.
