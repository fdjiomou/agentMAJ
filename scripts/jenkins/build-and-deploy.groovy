pipeline {
    agent any
    tools {
        maven 'maven 3.9.1'
    }
    environment {
        JAVA_HOME = '/opt/java/jdk-26.0.1'
    }

    stages {
        stage('Build with mvn') {
            steps {
                sh 'mvn clean package -P${targetEnv}'
            }
        }

        stage('Deploy with Ansible') {
            steps {
                sh 'echo Deploying to ${targetEnv}'
                ansiblePlaybook(
                        playbook: 'scripts/ansible/deploy-agent-monitoring.yml',
                        extraVars: [env: '${targetEnv}']
                )
            }
        }
    }
}