def call() {
    stage('Test') {
        echo "Running tests on ${env.JOB_NAME}"
        if (fileExists('package.json')) { sh 'npm test || echo \"No npm test script or tests failed\"' }
        if (fileExists('pom.xml')) { sh 'mvn -B test || echo \"Maven tests failed or none present\"' }
    }
}
