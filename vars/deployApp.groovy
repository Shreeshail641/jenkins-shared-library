def call(String serviceName) {
    stage("Deploy ${serviceName}") {
        echo "Deploying ${serviceName} using deployment.yaml"
        sh 'kubectl version --client || true'
        sh 'kubectl apply -f deployment.yaml'
        sh "kubectl rollout status deployment/${serviceName} --namespace=default --timeout=120s || true"
    }
}
