node {
    env.GRADLE_USER_HOME = "${WORKSPACE}/.gradle"

    git 'https://github.com/andersraberg/MiscExamples.git'

    dir('../common-catalog') {
        git 'https://github.com/andersraberg/common-catalog.git'
    }

    stage('Build') {
        sh './gradlew build --profile --configuration-cache --build-cache'
	junit '**/build/test-results/test/*.xml'
    }

    stage('Code coverage') {
        sh './gradlew jacocoTestReport --configuration-cache --build-cache'

        recordCoverage tools: [
            [parser: 'JACOCO', pattern: '**/build/reports/jacoco/test/jacocoTestReport.xml'] 
        ]	

    }

    stage('Sonar') {
        withSonarQubeEnv() {
            sh './gradlew sonar -Dsonar.projectKey=MiscExamples --configuration-cache --build-cache'
        }
    }

}
