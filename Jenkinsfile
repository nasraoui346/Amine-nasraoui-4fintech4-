pipeline {
    agent any

    // Noms identiques à ceux configurés dans Administrer Jenkins → Tools
    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    environment {
        // ⚠️ Remplace par TON identifiant Docker Hub
        DOCKERHUB_USER = 'houmaaaaaaaa'
        IMAGE_NAME     = "${DOCKERHUB_USER}/nasraouiamine-4fintech4-devops"
        IMAGE_TAG      = "${BUILD_NUMBER}"
    }

    // Déclenchement automatique par le webhook GitHub
    triggers {
        githubPush()
    }

    stages {

        stage('Checkout') {
            steps {
                // Récupère le code depuis le repo configuré dans le job
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Tests') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} -t ${IMAGE_NAME}:latest ."
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-credentials',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_PASS')]) {
                    sh 'echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin'
                    sh "docker push ${IMAGE_NAME}:${IMAGE_TAG}"
                    sh "docker push ${IMAGE_NAME}:latest"
                }
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
        success {
            echo "✅ Pipeline réussi : ${IMAGE_NAME}:${IMAGE_TAG} publiée sur Docker Hub"
        }
        failure {
            echo '❌ Le pipeline a échoué, consulte la Console Output.'
        }
    }
}
