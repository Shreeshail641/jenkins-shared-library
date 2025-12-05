def call() {
    stage('Build') {
        echo "Running build on ${env.JOB_NAME}"
        if (fileExists('package.json')) { sh 'npm install' }
        if (fileExists('pom.xml')) { sh 'mvn -B -DskipTests clean package' }
    }
}
