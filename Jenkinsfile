pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                git 'repo-url'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('Report') {
            steps {
                echo 'Execution Completed'
            }
        }
    }
}