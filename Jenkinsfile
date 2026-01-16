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
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando pruebas'
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Empaquetando aplicación'
                sh 'mvn package'
            }
        }
    }
}
