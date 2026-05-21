pipeline {

    agent any

    tools {
        maven 'maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/shargunapandiyan1999/SeleniumCucumberFramework.git'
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