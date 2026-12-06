# Instrucciones de demostración

1. Abrir el repositorio y las pestañas de Jenkins, Actions, CircleCI y GHCR.
2. Realizar un cambio de documentación no funcional en una rama autorizada.
3. Ejecutar `git add`, `git commit` y `git push` mostrando el SHA.
4. Esperar Poll SCM en Jenkins; comprobar la causa automática.
5. Abrir las ejecuciones de Actions y CircleCI del mismo SHA.
6. Mostrar 32 pruebas, construcción de API y PostgreSQL, humo y artefactos.
7. En GHCR, mostrar las etiquetas por SHA solo después de una publicación real.

El token GHCR se crea en GitHub con alcance mínimo `write:packages` (y
`read:packages` para validar descarga), se guarda como secreto de CircleCI y
nunca se pega en el chat ni en archivos versionados.

## Conexión de CircleCI (acción pendiente del usuario)

1. Entrar a `https://app.circleci.com/` con la cuenta de GitHub.
2. Seleccionar la organización y **Projects** → **Set Up Project**.
3. Buscar `JesusGalvis05/Repuestos_SAS`, elegir la rama de trabajo y confirmar
   que CircleCI lea `.circleci/config.yml`.
4. En **Project Settings → Environment Variables**, crear `GHCR_OWNER` con el
   nombre de usuario y `GHCR_TOKEN` con el token; marcarlo como secreto.
5. Ejecutar el proyecto y guardar el enlace, SHA, duración y artefactos.

CircleCI Free se basa en créditos: la documentación consultada indica 30.000
créditos mensuales para uso personal y 1 GB de transferencia/2 GB-mes de
almacenamiento incluidos; al agotarse los créditos los builds personales se
bloquean hasta la siguiente recarga. La cuenta debe confirmar que su plan y
organización tienen esas condiciones antes de ejecutar.
