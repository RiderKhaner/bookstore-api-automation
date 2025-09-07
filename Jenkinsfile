pipeline {
    agent any

    environment {
        JAVA_HOME = tool name: 'Java_17', type: 'jdk'
        MAVEN_HOME = tool name: 'Maven_3', type: 'maven'
        PATH = "${JAVA_HOME}/bin:${MAVEN_HOME}/bin:${env.PATH}"
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/RiderKhaner/bookstore-api-automation.git'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'mvn clean verify'
            }
        }

        stage('Publish Cucumber Reports') {
            steps {
                cucumber buildStatus: null,
                         fileIncludePattern: 'target/cucumber-reports/*.json',
                         jsonReportDirectory: 'target/cucumber-reports',
                         sortingMethod: 'ALPHABETICAL',
                         trendDays: 7
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/cucumber-reports/*.json', allowEmptyArchive: true
            junit 'target/surefire-reports/*.xml'
        }
        failure {
            echo 'Build failed!'
        }
    }
}