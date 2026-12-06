pipelineJob('JG-Repuestos') {
    description('Entrega 2: pruebas, construccion y prueba de humo desde GitHub.')
    parameters {
        stringParam('BRANCH', 'mejoras/entregas-1-2', 'Rama publicada que contiene el Jenkinsfile.')
    }
    triggers {
        scm('H/5 * * * *')
    }
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url(System.getenv('JG_REPOSITORY_URL'))
                        if (System.getenv('JG_GITHUB_TOKEN')) {
                            credentials('jg-github')
                        }
                    }
                    branch('${BRANCH}')
                }
            }
            scriptPath('Jenkinsfile')
            lightweight(false)
        }
    }
}
