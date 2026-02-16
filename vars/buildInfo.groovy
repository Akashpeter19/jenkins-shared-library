def call() {
    echo "===== BUILD INFORMATION ====="
    echo "Job Name: ${env.JOB_NAME}"
    echo "Build Number: ${env.BUILD_NUMBER}"
    echo "Build URL: ${env.BUILD_URL}"
    echo "============================="
}

