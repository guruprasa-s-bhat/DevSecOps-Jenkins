pipeline {
    agent { label 'docker-maven-trivy' }

    stages {
        stage('Trivy FS Scan') {
            steps {
                sh 'trivy fs --exit-code 1 --severity HIGH,CRITICAL .'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withCredentials([string(credentialsId: 'Sonar-token', variable: 'SONAR_TOKEN')]) {
                    withSonarQubeEnv('SonarQube') {
                        sh '''
                            mvn sonar:sonar \
                            -Dsonar.projectKey=my-project \
                            -Dsonar.projectName=my-project \
                            -Dsonar.token=$SONAR_TOKEN
                        '''
                    }
                }
            }
        }
    }
}
