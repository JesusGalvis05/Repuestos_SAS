# Estado de las correcciones

Trabajo en curso. El 6 de diciembre de 2026 Docker inició y se ejecutó el
pipeline compartido localmente con recursos temporales `revision-20261206b`.
La primera tentativa encontró un problema de codificación en Windows; se corrigió
la salida de consola y la segunda ejecución finalizó correctamente.

| Trabajo | Estado |
| --- | --- |
| Diagnóstico y requisitos | Documentos iniciales; completar inventario y referencias APA |
| PostgreSQL propio | Dockerfile construido en el pipeline local; Compose de desarrollo pendiente de recreación segura |
| Pipeline dos imágenes | Construcción, inspección, comparación con contenedores y humo aprobados localmente |
| Poll SCM | Cambio local preexistente; detección automática pendiente |
| Credenciales | JCasC declara `jg-github`; comprobar acceso real y revisar historial |
| Seguridad | Revisión completa de secretos y del historial pendiente |
| Pruebas del coordinador | 12 aprobadas el 6 de diciembre de 2026 |
| 32 pruebas y primera entrega | 32 aprobadas, cero omitidas; roundtrip de desarrollo aprobado; persistencia tras recreación pendiente |
| GitHub Actions | Validación de los cambios pendientes de publicación y autorización |

Los reportes reales están en `evidencias/ci-revision-20261206b/`. Jenkins y los
servicios de desarrollo respondieron saludables. No se ha realizado push ni merge.
