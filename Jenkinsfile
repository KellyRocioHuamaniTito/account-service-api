pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Clonando el repositorio'
            }
        }

        stage('Build') {
            steps {
                echo 'Compilando el proyecto'
                sh 'chmod +x mvnw'
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando pruebas'
                sh './mvnw test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Analizando código con SonarQube'

                script {
                    // 🔹 Jenkins obtiene la ruta real del scanner
                    def scannerHome = tool 'SonarScanner'

                    withSonarQubeEnv('SonarQube') {
                        sh """
                          ${scannerHome}/bin/sonar-scanner \
                          -Dsonar.projectKey=account-service-api \
                          -Dsonar.projectName=account-service-api \
                          -Dsonar.sources=src/main/java \
                          -Dsonar.tests=src/test/java \
                          -Dsonar.java.binaries=target
                        """
                    }
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Empaquetando aplicación'
                sh './mvnw package'
            }
        }
    }
}
