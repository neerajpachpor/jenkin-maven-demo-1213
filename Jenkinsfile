pipeline {
    agent any

    tools {
        jdk 'jdk21'
        maven 'mymaven'
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build and Test') {
            steps { sh 'mvn -B clean verify' }
            post {
                always { junit 'target/surefire-reports/*.xml' }
            }
        }
        stage('Package') {
            steps { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true 
	    sh 'java -cp target/classes com.example.App Ada'}

        }
    }
}
