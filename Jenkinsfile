pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {

            steps {

                git branch: 'main',
                    url: 'https://github.com/Trip-Harshit2505/DDT_DEMO.git'
            }
        }

        stage('Build and Test') {

            steps {

                bat 'mvn clean test'
            }
        }
    }
}