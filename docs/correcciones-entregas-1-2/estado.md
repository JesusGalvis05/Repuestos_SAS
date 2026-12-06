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
| Poll SCM | `JG-Repuestos-auto` build 2 iniciado por SCM y aprobado |
| Credenciales | `jg-github` confirmado en almacén y utilizado para clonar |
| Seguridad | Búsqueda de secretos conocidos y patrones en archivos e historial sin coincidencias; alcance limitado |
| Pruebas del coordinador | 12 aprobadas el 6 de diciembre de 2026 |
| 32 pruebas y primera entrega | 32 aprobadas; roundtrip y persistencia tras recreación verificados |
| GitHub Actions | Ambos workflows aprobados en `1f81eb6` |

Los reportes reales están en `evidencias/ci-revision-20261206b/`. Jenkins y los
servicios de desarrollo respondieron saludables. No se ha realizado push ni merge.
