pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/shargunapandiyan1999/SeleniumCucumberFramework.git'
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