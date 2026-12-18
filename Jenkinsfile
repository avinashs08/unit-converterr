
pipeline {
    agent any

    environment {
        DOCKER_IMAGE = 'avinashs08/unit-converterr'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven Build and Test') {
            steps {
                echo 'Building Unit Converter'
                bat 'mvn clean package'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image'

                bat 'docker build -t %DOCKER_IMAGE%:%BUILD_NUMBER% .'

                bat 'docker tag %DOCKER_IMAGE%:%BUILD_NUMBER% %DOCKER_IMAGE%:latest'
            }
        }

        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentialss',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )
                ]) {
                    powershell '''
                        $env:DOCKER_PASS | docker login -u $env:DOCKER_USER --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }

                        docker push "$env:DOCKER_IMAGE:$env:BUILD_NUMBER"

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }

                        docker push "$env:DOCKER_IMAGE:latest"

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Unit Converter image uploaded successfully!'
        }

        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
