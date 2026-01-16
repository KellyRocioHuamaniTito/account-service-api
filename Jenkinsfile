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

        stage('Package') {
            steps {
                echo 'Empaquetando aplicación'
                sh './mvnw package'
            }
        }
    }
}
