pipeline {

    // Indica que Jenkins puede usar cualquier agente disponible
    // En este caso, el contenedor Jenkins levantado con Docker
    agent any

    // Definición de las etapas del pipeline
    stages {

        // ========================
        // ETAPA 1: CHECKOUT
        // ========================
        stage('Checkout') {
            steps {
                // Mensaje informativo que aparece en la consola
                echo 'Clonando el repositorio'
                
                // El código se clona automáticamente desde GitHub
                // porque el job está configurado con SCM
            }
        }

        // ========================
        // ETAPA 2: BUILD
        // ========================
        stage('Build') {
            steps {
                echo 'Compilando el proyecto'

                // Se otorgan permisos de ejecución al Maven Wrapper
                // Esto es necesario en entornos Linux (Docker/Jenkins)
                sh 'chmod +x mvnw'

                // Se ejecuta la compilación del proyecto
                // Descarga dependencias y valida que el código compile
                sh './mvnw clean compile'
            }
        }

        // ========================
        // ETAPA 3: TEST
        // ========================
        stage('Test') {
            steps {
                echo 'Ejecutando pruebas'

                // Ejecuta las pruebas unitarias del proyecto
                // Si alguna prueba falla, el pipeline se detiene
                sh './mvnw test'
            }
        }

        // ========================
        // ETAPA 4: PACKAGE
        // ========================
        stage('Package') {
            steps {
                echo 'Empaquetando aplicación'

                // Genera el archivo JAR del proyecto
                // El artefacto queda listo para despliegue
                sh './mvnw package'
            }
        }
    // ========================
        // ETAPA 5: SONARQUBE
        // ========================
        stage('SonarQube Analysis') {
            steps {
                echo 'Analizando código con SonarQube'

                // ⚠️ El nombre 'SonarQube' DEBE coincidir
                // con el Name que configuraste en:
                // Manage Jenkins → System → SonarQube servers
                withSonarQubeEnv('SonarQube') {
                    sh './mvnw sonar:sonar'
                }
            }
        }
    }
}
    

