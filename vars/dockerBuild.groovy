def call(String imageName) {
    stage('Container Build & Push (podman)') {
        echo "Building and pushing ${imageName}:latest with podman"
        withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
            sh "podman --version || true"
            sh "echo \$DOCKER_PASS | podman login docker.io -u \$DOCKER_USER --password-stdin"
            sh "podman build -t ${imageName}:latest ."
            sh "podman push ${imageName}:latest"
            sh "podman logout docker.io || true"
        }
    }
}
