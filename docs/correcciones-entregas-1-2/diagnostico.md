# Diagnóstico inicial y plan de corrección

Revisión del 6 de diciembre de 2026, rama `mejoras/entregas-1-2`.
Había cambios locales previos en `.vscode/settings.json` y `jenkins/jobs.groovy`.
El segundo añade Poll SCM cada cinco minutos; debe conservarse y probarse.

| Observación | Estado inicial | Plan |
| --- | --- | --- |
| Versiones Docker | Backend, PostgreSQL y Jenkins usan etiquetas específicas; revisar todas las rutas y tests | Inventario y verificación de imágenes |
| Comunicación | `POSTGRES_HOST=db` y roundtrip existentes; evidencia histórica real | Repetir sin tocar datos reales y conservar salida |
| Secretos | `.env` ignorado y credencial `jg-github` en Credentials mediante JCasC | Revisar archivos e historial sin publicar valores |
| Requisitos Jenkins | Faltaba descripción completa de requisitos y plugins | Elaborar documento con fuentes oficiales |
| Integración automática | Poll SCM añadido en cambio local previo, sin prueba de disparo | Verificar configuración y ejecución originada por SCM |
| Dos imágenes | Backend construido; PostgreSQL oficial descargado | Dockerfile PostgreSQL y construcción/inspección en CI |
| Pipeline y pruebas | Había 32 pruebas y evidencias históricas exitosas | Reejecutar completo y comparar imágenes realmente usadas |

Docker Desktop no respondió durante la revisión inicial. Los resultados históricos
no demuestran que el entorno actual esté funcionando. La comprobación de Poll SCM
requiere publicar un commit después de autorización expresa y esperar la consulta.
No se inicia trabajo de la tercera entrega.
