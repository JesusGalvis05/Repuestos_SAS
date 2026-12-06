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
| 2 | Credenciales | JCasC creaba `jg-github` | Jenkins build 4 descargó el repositorio privado; `capturas/01-credenciales.png` muestra el identificador | Verificado |
| 2 | Inicio automático | Se ejecutaba manualmente | `JG-Repuestos-auto` build 2: causa SCM, commit `1f81eb6`; `origen.json` y `capturas/04-build-automatico.png` | Cumplido y verificado |
| 2 | Construcción de dos imágenes | PostgreSQL descargado directamente | Dockerfile propio, imágenes etiquetadas e inspeccionadas; Jenkins 4 y Actions `47689492031` | Verificado |
| 2 | Pruebas, humo y limpieza | 32 pruebas históricas | Jenkins 4: 32 aprobadas; health, ready y roundtrip; limpieza | Verificado |
| 2 | Diagrama de CI | Evidencias anteriores incompletas | `flujo.mmd` y `arquitectura.mmd` | Documentado en Mermaid, exportable a imagen |

## Reproducción

Desde la raíz, con Docker Desktop activo: `python scripts/configure.py`, luego
`docker compose up --build -d --wait`. Para Jenkins: `python scripts/configure_jenkins.py`
y `docker compose --env-file jenkins/.env -f jenkins/compose.yaml up --build -d --wait`.
Las credenciales reales permanecen en archivos ignorados. Poll SCM requiere Jenkins,
Docker Desktop y acceso a GitHub activos.

El trabajo `JG-Repuestos` es manual. El trabajo `JG-Repuestos-auto` consulta
únicamente la rama de mejoras; no es un pipeline multirrama. Sus ejecuciones
iniciales se conservan por separado. Ambos utilizan el almacén de credenciales.

Los registros de Jenkins 4 están en `evidencias/jenkins/4/`; los de Actions en
`evidencias/github-actions/47689492031/` y `47689492089/`. El archivo
`jenkins/4/build.json` conserva los identificadores de ambas imágenes.

La ejecución automática `JG-Repuestos-auto/2` se inició por un cambio SCM, según
su causa `SCMTriggerCause`. Ejecutó el commit `1f81eb6`, aprobó 32 pruebas y las
etapas de construcción y humo. GitHub Actions aprobó ese mismo commit en
https://github.com/JesusGalvis05/Repuestos_SAS/actions/runs/47691063981.

En la primera configuración se observó que una rama parametrizada no detectaba
el cambio. Se creó un trabajo automático de rama fija y se conservó el trabajo
manual anterior. Durante el arranque inicial fue necesario reiniciar Jenkins una
vez para que cargara el nuevo trabajo creado por JCasC.

Los logs de construcción de imágenes alternativas están en `evidencias/`.
Las capturas de GitHub Actions del panel gráfico se deben tomar abriendo los
enlaces de las ejecuciones en la pestaña Actions; los archivos JSON conservan
respuestas reales de la API y los artefactos descargados.

## Capturas que faltan

- En GitHub, abrir [Actions del commit final](https://github.com/JesusGalvis05/Repuestos_SAS/actions/runs/47691822696)
  y capturar la pantalla del trabajo aprobado y su commit.
- En Docker Desktop, abrir **Containers**, desplegar `jg-repuestos` y capturar
  los contenedores `api` y `db` saludables. Los comandos reales están registrados
  en `evidencias/docker-ps.txt` y `docker-compose-ps.txt`.
- Para el diagrama, abrir `flujo.mmd` o `arquitectura.mmd` en un visor Mermaid y
  exportarlo como SVG o PNG para incorporarlo al documento académico.

El build manual final de Jenkins #5 ejecutó el commit `12dbdbe`, aprobó 32
pruebas y utilizó el identificador `jenkins-jg-repuestos-5`. Los identificadores
de las imágenes y el XML se encuentran en `evidencias/jenkins/JG-Repuestos/5/`.
