pipeline {
    agent any

    environment {
        DOCKER_IMAGE = "sabarishselva23/interest-calculator:latest"
    }

    stages {

        stage('Clone Repository') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Tythebuilder/interest-calculator.git'
            }
        }
        stage('Build with Maven') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Run JUnit Tests') {
            steps {
                bat 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "docker build -t %DOCKER_IMAGE% ."
            }
        }

        stage('Push to DockerHub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    bat """
                        docker login -u %DOCKER_USER% -p %DOCKER_PASS% || echo Login warning - continuing
                        docker push %DOCKER_IMAGE%
                    """
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                bat 'kubectl --kubeconfig="C:\\Users\\sabari\\.kube\\config" apply -f deployment.yaml --validate=false'
                bat 'kubectl --kubeconfig="C:\\Users\\sabari\\.kube\\config" get pods'
                bat 'kubectl --kubeconfig="C:\\Users\\sabari\\.kube\\config" get services'
            }
        }

    }

    post {
        success {
            echo 'CI/CD Pipeline executed successfully! Interest Calculator deployed.'
        }
        failure {
            echo 'Pipeline failed. Please check the logs.'
        }
    }
}
