pipeline {
    agent any

    environment {
        EC2_HOST = "3.144.145.161"
        EC2_USER = "ec2-user"
        APP_DIR  = "/opt/miapp"
        JAR_NAME = "app.jar"
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checkout del código'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compilando proyecto'
                sh 'chmod +x mvnw'
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando tests'
                sh './mvnw test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Análisis SonarQube'
                script {
                    def scannerHome = tool 'SonarScanner'
                    withSonarQubeEnv('SonarQube') {
                        sh """
                          ${scannerHome}/bin/sonar-scanner \
                          -Dsonar.projectKey=banking-api \
                          -Dsonar.projectName=banking-api \
                          -Dsonar.sources=src/main/java \
                          -Dsonar.tests=src/test/java \
                          -Dsonar.java.binaries=target
                        """
                    }
                }
            }
        }

        // 🔒 BLOQUEO DE SEGURIDAD
        stage('Quality Gate') {
            steps {
                echo 'Esperando resultado del Quality Gate de SonarQube'
                timeout(time: 2, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Empaquetando aplicación'
                sh './mvnw package'
            }
        }

        stage('Deploy to EC2') {
            steps {
                echo 'Deploy a EC2'

                sshagent(credentials: ['ec2-ssh-key']) {

                    sh """
                      ssh -o StrictHostKeyChecking=no ${EC2_USER}@${EC2_HOST} '
                        if [ -f ${APP_DIR}/${JAR_NAME} ]; then
                          cp ${APP_DIR}/${JAR_NAME} ${APP_DIR}/backups/${JAR_NAME}.\$(date +%Y%m%d%H%M%S)
                        fi
                      '
                    """

                    sh """
                      JAR_FILE=\$(ls target/*.jar | head -n 1)
                      echo "Usando JAR: \$JAR_FILE"

                      scp -o StrictHostKeyChecking=no \$JAR_FILE \
                      ${EC2_USER}@${EC2_HOST}:${APP_DIR}/${JAR_NAME}
                    """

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
