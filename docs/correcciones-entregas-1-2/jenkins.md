# Características para ejecutar Jenkins

## Equipo y recursos

Equipo informado: Lenovo LOQ 15IAX9E, Intel Core i7-12650HX, 16 GB DDR5,
SSD de 1 TB y Windows. La disponibilidad real de RAM y espacio depende del uso.
Docker Desktop requiere virtualización habilitada y un motor Linux operativo.

La guía oficial de Jenkins indica un mínimo de 256 MB de RAM y 1 GB de disco,
con 10 GB mínimos recomendados para Jenkins en Docker; para un equipo pequeño
recomienda 4 GB o más de RAM y 50 GB de disco. Son cifras generales de Jenkins,
no garantías para este proyecto. Para el laboratorio se recomienda disponer de
al menos 8 GB de RAM total, preferiblemente 16 GB, espacio libre suficiente y
evitar compilaciones simultáneas. Docker, PostgreSQL, Jenkins y el sistema operativo
comparten esos recursos. Fuente: https://www.jenkins.io/doc/book/installing/docker/

## Software y plugins

| Componente | Versión declarada | Uso |
| --- | --- | --- |
| Jenkins | 2.580.2 LTS, Java 21 | Servidor de integración |
| Docker CLI | 29.9.2 | Construir y ejecutar contenedores |
| Python | 3.12.16 en backend | Aplicación y pruebas |
| PostgreSQL | 17.11-bookworm | Base de datos |
| Compose | Plugin incluido en imagen CLI | Orquestación |
| Git y GitHub | Versión del ejecutable pendiente de comprobar | Control de versiones y repositorio |

Las versiones de Windows, Docker Desktop, Git y demás herramientas locales deben
recogerse en la validación real; una versión declarada no verifica su ejecución.

| Plugin directo | Versión | Función y motivo |
| --- | --- | --- |
| Configuration as Code | 2147.v8a_8d38668c72 | Configurar Jenkins de forma reproducible |
| Pipeline | 608.v67378e9d3db_1 | Ejecutar Jenkinsfile |
| Git | 5.11.0 | Consultar repositorio |
| JUnit | 1458.1460.vd53b_087eeb_2c | Publicar XML de Pytest |
| Pipeline Stage View | 2.41 | Visualizar etapas |
| Job DSL | 3752.vb_199526b_20c3 | Crear el trabajo desde código |
| Credentials Binding | 728.v902a_273b_8947 | Facilitar uso de credenciales en trabajos |
| Timestamper | 1.30 | Mostrar tiempos en la consola |

Son plugins declarados directamente; sus dependencias transitivas se resuelven
durante la construcción de la imagen y no se enumeran aquí como directas.

Compose y JCasC facilitan reconstruir y versionar la instalación, separan el
servidor del Windows anfitrión y mantienen datos en un volumen. Requieren mantener
imágenes y plugins y disponer de recursos para Docker. El socket Docker permite
control amplio del motor: se limita al laboratorio local y a código confiable.
La credencial del repositorio se registra en Jenkins Credentials vía JCasC con
el identificador `jg-github`; su valor se proporciona mediante entorno local.
Esto no convierte las variables de entorno en un almacén de secretos aislado.

Referencias oficiales: https://plugins.jenkins.io/configuration-as-code/ y
https://www.jenkins.io/doc/book/security/credentials/.
