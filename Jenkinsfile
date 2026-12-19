// Jenkins + Kubernetes pipeline - Mohit Gadilohar
// Tools in Jenkins must be named exactly: jdk  and  maven3
// (Manage Jenkins -> Tools -> JDK name = jdk, Maven name = maven3)

pipeline {
    agent any

    tools {
        jdk 'jdk'
        maven 'maven3'
    }

    environment {
        IMAGE_NAME = 'my-k8s-app'
        IMAGE_TAG  = 'latest'
        // If you want to push to DockerHub, change this to YOUR DockerHub username
        // Example: DOCKERHUB_USER = 'mohitlohar1555'
        DOCKERHUB_USER = 'YOUR-DOCKERHUB-USERNAME'
    }

    stages {

        stage('Git Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Code Compile') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'mvn clean compile'
            }
        }

        stage('Code Build') {
            steps {
                // Runs the simple test and creates target/app.jar
                sh 'mvn package'
                sh 'ls -lh target/'
            }
        }

        stage('Docker Build') {
            steps {
                script {
                    def dockerOk = sh(script: 'command -v docker', returnStatus: true)
                    if (dockerOk != 0) {
                        echo 'WARNING: docker command not found on this Jenkins machine. Skipping Docker Build stage.'
                        echo 'Install Docker on Jenkins server, then run pipeline again.'
                    } else {
                        sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
                        sh "docker images | grep ${IMAGE_NAME} || true"
                    }
                }
            }
        }

        // OPTIONAL: DockerHub Push stage.
        // To use it:
        // 1. Change DOCKERHUB_USER above to your DockerHub username.
        // 2. In Jenkins: Manage Jenkins -> Credentials -> Add -> Username with password
        //    ID must be: dockerhub-creds   (username = DockerHub username, password = DockerHub password/token)
        // 3. Remove the /* and */ around this stage.
        /*
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh "docker tag ${IMAGE_NAME}:${IMAGE_TAG} ${DOCKERHUB_USER}/${IMAGE_NAME}:${IMAGE_TAG}"
                    sh "docker push ${DOCKERHUB_USER}/${IMAGE_NAME}:${IMAGE_TAG}"
                }
            }
        }
        */

        stage('Deploy to Kubernetes') {
            steps {
                script {
                    def kubectlOk = sh(script: 'command -v kubectl', returnStatus: true)
                    if (kubectlOk != 0) {
                        echo 'WARNING: kubectl command not found on this Jenkins machine. Skipping Kubernetes deploy stage.'
                        echo 'Install kubectl and connect it to your cluster (minikube / kubeadm / EKS), then run pipeline again.'
                        echo 'Manual deploy commands: kubectl apply -f k8s/  &&  kubectl rollout status deployment/my-k8s-app'
                    } else {
                        sh 'kubectl apply -f k8s/'
                        sh 'kubectl rollout status deployment/my-k8s-app --timeout=120s'
                        sh 'kubectl get pods,svc'
                    }
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Pipeline finished. Check app with: kubectl get pods,svc'
        }
        failure {
            echo 'FAILED: Open Console Output and check the first ERROR line.'
        }
    }
}
