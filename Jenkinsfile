pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build And Execute Tests') {
            steps {

                bat '"C:\\Program Files\\Apache\\apache-maven-3.9.16\\bin\\mvn.cmd" clean test'

            }
        }

    }

    post {

        always {

            archiveArtifacts artifacts: 'reports/**/*', allowEmptyArchive: true

            archiveArtifacts artifacts: 'screenshots/**/*', allowEmptyArchive: true

            archiveArtifacts artifacts: 'test-output/**/*', allowEmptyArchive: true

        }

        success {

            echo 'Build Successful'

        }

        failure {

            echo 'Build Failed'

        }
    }
}