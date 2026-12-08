pipelineJob('JG-Repuestos') {
    description('Entrega 2: pruebas, construccion y prueba de humo desde GitHub.')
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
                    branch('*/entrega-3')
                }
            }
            scriptPath('Jenkinsfile')
            lightweight(false)
        }
    }
}

pipelineJob('JG-Repuestos-auto') {
    description('Sondea la rama entrega-3 y ejecuta el pipeline cuando cambia.')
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
                    branch('*/entrega-3')
                }
            }
            scriptPath('Jenkinsfile')
            lightweight(false)
        }
    }
}

pipelineJob('JG-Repuestos-entrega-3-auto') {
    description('Sondea la rama entrega-3 y ejecuta el pipeline cuando cambia.')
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
                    branch('*/entrega-3')
                }
            }
            scriptPath('Jenkinsfile')
            lightweight(false)
        }
    }
}
