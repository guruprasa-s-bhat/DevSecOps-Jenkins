pipeline {
    agent { label 'docker-maven-trivy' }
    environment {
        SONAR_URL = 'http://172.16.0.4:9000'
        SONAR_PROJECT_KEY = 'my-project'
        ACR_NAME = 'myapprege'
        ACR_URL = 'myapprege.azurecr.io'
    }

    stages {
        stage('Trivy FS Scan') {
            steps {
                sh 'trivy fs --exit-code 1 --severity HIGH,CRITICAL .'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean verify'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withCredentials([string(credentialsId: 'Sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh '''
                        mvn sonar:sonar \
                        -Dsonar.projectKey=$SONAR_PROJECT_KEY \
                        -Dsonar.host.url=$SONAR_URL \
                        -Dsonar.token=$SONAR_TOKEN
                    '''
                }
            }
        }
        stage('Login to ACR') {
            steps {
                sh '''
                    az login --identity
                    az acr login --name $ACR_NAME
                '''
            }
        }
    }
}
