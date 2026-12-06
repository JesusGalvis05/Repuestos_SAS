# Comparación de herramientas

La tabla se completa solo con mediciones reales. Los tiempos de Jenkins y
Actions deben copiarse de sus ejecuciones; CircleCI queda pendiente hasta que
exista una ejecución real.

| Aspecto | Jenkins | GitHub Actions | CircleCI |
|---|---|---|---|
| Configuración | `Jenkinsfile`, JCasC y Compose | `.github/workflows/jenkins-parity.yml` | `.circleci/config.yml` |
| Ejecución | Equipo local/Docker Desktop | Runner hospedado Ubuntu | VM hospedada `ubuntu-2404` |
| Disparo | Poll SCM | push / pull request | push / pull request al conectar el proyecto |
| Credenciales | IDs del almacén Jenkins | Secretos del repositorio/entorno | Variables protegidas del proyecto |
| Docker Compose | Directo en agente | Directo en runner | Directo en machine executor |
| Costos | Recursos locales | Cuota del repositorio/plan | Plan Free y créditos; validar cuenta |
| Tiempos | Pendiente registrar por etapa | Pendiente registrar por etapa | Pendiente de ejecución real |
| Ventaja | Control local y JCasC | Integración nativa con GitHub | Segundo proveedor administrado |
| Riesgo | Consume RAM local | Límites de minutos/runner | Créditos y configuración de integración |
