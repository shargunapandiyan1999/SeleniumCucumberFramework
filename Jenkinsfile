pipeline{
    agent any

    stages{
        stage('Checkout'){
            steps{
                echo 'Pulling code from GitHub' 
            }
        }

        stage('Build'){
            steps{
                bat 'mvn clean test'
            }
        }

        stage('report'){
            steps{
                echo 'Execution Completed'
            }
        }
    }
}