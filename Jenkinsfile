pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK17'
    }

    environment {
        WAR_FILE = 'target/untitled.war'
        TOMCAT_WEBAPPS = 'C:\\Users\\Dhruv Hogade\\Downloads\\apache-tomcat-10.1.57\\apache-tomcat-10.1.57\\webapps'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('Package WAR') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: "${WAR_FILE}", fingerprint: true
            }
        }

        stage('Deploy to Tomcat') {
            when {
                expression {
                    return env.TOMCAT_WEBAPPS?.trim()
                }
            }
            steps {
                bat 'copy /Y target\\untitled.war "%TOMCAT_WEBAPPS%\\untitled.war"'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}
