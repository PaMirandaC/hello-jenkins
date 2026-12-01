pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Compilando el código fuente...'
                sh '''
                    mkdir -p build
                    javac -d build src/HelloWorld.java
                    jar cfe build/app.jar HelloWorld -C build HelloWorld.class
                '''
            }
        }

        stage('Test') {
            steps {
                echo 'Ejecutando pruebas unitarias...'
                sh '''
                    mkdir -p build/test
                    javac -cp build -d build/test test/HelloWorldTest.java
                    java -cp build:build/test HelloWorldTest
                '''
            }
        }

        stage('Deploy') {
            steps {
                echo 'Desplegando en entorno de prueba...'
                sh '''
                    mkdir -p $JENKINS_HOME/test-env
                    cp build/app.jar $JENKINS_HOME/test-env/app.jar
                    java -jar $JENKINS_HOME/test-env/app.jar
                '''
            }
        }
    }
}