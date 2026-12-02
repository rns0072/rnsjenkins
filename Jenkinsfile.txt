pipeline{
    agent any
    stages{
        stage('Checkout'){
            steps{
                checkout scm
            }
        }
        stage('Build'){
            steps{
               echo 'compiling the java application'
               bat 'javac App.java AppTest.java'
            }
        }
        stage('Test'){
            steps{
                echo 'executing automated tests'
                bat 'java -cp . AppTest'
            }
        }
        stage('run application'){
            steps{
                echo 'running  java application'
                bat 'java -cp . App'
            }
        }
    }
    post{
        success{
            echo 'CI pipeline completed successfully'
        }
        failure{
            echo 'CI pipeline failed'
        }
    }
}