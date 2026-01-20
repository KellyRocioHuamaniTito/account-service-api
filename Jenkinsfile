pipeline {
    agent any

    environment {
        EC2_HOST = "3.144.145.161"      // IP pública de tu EC2
        EC2_USER = "ec2-user"
        APP_DIR  = "/opt/miapp"
        JAR_NAME = "app.jar"
    }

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

        // 🔥 NUEVO STAGE: DEPLOY
        stage('Deploy to EC2') {
            steps {
                echo 'Desplegando aplicación en EC2'

                sshagent(credentials: ['ec2-ssh-key']) {

                    // Backup del jar anterior (si existe)
                    sh """
                      ssh -o StrictHostKeyChecking=no ${EC2_USER}@${EC2_HOST} '
                        if [ -f ${APP_DIR}/${JAR_NAME} ]; then
                          cp ${APP_DIR}/${JAR_NAME} ${APP_DIR}/backups/${JAR_NAME}.\$(date +%Y%m%d%H%M%S)
                        fi
                      '
                    """

                    // Copiar el nuevo jar
                    sh """
                      scp -o StrictHostKeyChecking=no target/*.jar \
                      ${EC2_USER}@${EC2_HOST}:${APP_DIR}/${JAR_NAME}
                    """

                    // Reiniciar el servicio
                    sh """
                      ssh -o StrictHostKeyChecking=no ${EC2_USER}@${EC2_HOST} '
                        sudo systemctl restart miapp &&
                        sudo systemctl status miapp --no-pager
                      '
                    """
                }
            }
        }
    }
}