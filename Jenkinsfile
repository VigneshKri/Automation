pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK21'
    }

    environment {
        MAVEN_OPTS = '-Xmx1024m'
        BROWSER = "${params.BROWSER ?: 'chromium'}"
        HEADLESS = "${params.HEADLESS ?: 'true'}"
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chromium', 'firefox', 'webkit'], description: 'Select browser for test execution')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run tests in headless mode')
        string(name: 'TEST_SUITE', defaultValue: 'testng.xml', description: 'TestNG suite file to execute')
    }

    options {
        timestamps()
        timeout(time: 60, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo "Checked out branch: ${env.GIT_BRANCH}"
            }
        }

        stage('Setup Environment') {
            steps {
                script {
                    echo "Setting up test environment..."
                    echo "Browser: ${BROWSER}"
                    echo "Headless Mode: ${HEADLESS}"
                }
            }
        }

        stage('Install Dependencies') {
            steps {
                sh 'mvn clean install -DskipTests'
                echo "Dependencies installed successfully"
            }
        }

        stage('Install Playwright Browsers') {
            steps {
                sh 'mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install --with-deps"'
                echo "Playwright browsers installed"
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    try {
                        sh """
                            mvn test \
                            -Dbrowser=${BROWSER} \
                            -Dheadless=${HEADLESS} \
                            -DsuiteXmlFile=${params.TEST_SUITE}
                        """
                    } catch (Exception e) {
                        currentBuild.result = 'UNSTABLE'
                        echo "Tests completed with failures"
                    }
                }
            }
        }

        stage('Publish Reports') {
            steps {
                script {
                    // Archive Extent Reports
                    archiveArtifacts artifacts: 'test-output/ExtentReports/**/*', allowEmptyArchive: true

                    // Publish HTML Report
                    publishHTML(target: [
                        allowMissing: true,
                        alwaysLinkToLastBuild: true,
                        keepAll: true,
                        reportDir: 'test-output/ExtentReports',
                        reportFiles: 'ExtentReport.html',
                        reportName: 'Extent Test Report'
                    ])

                    // Publish TestNG Results
                    testNG(testResultsPattern: 'target/surefire-reports/testng-results.xml')
                }
            }
        }
    }

    post {
        always {
            echo "Pipeline execution completed"
            
            // Clean up workspace
            cleanWs(
                cleanWhenNotBuilt: false,
                deleteDirs: true,
                disableDeferredWipeout: true,
                notFailBuild: true,
                patterns: [
                    [pattern: 'test-output/**', type: 'EXCLUDE'],
                    [pattern: 'target/surefire-reports/**', type: 'EXCLUDE']
                ]
            )
        }

        success {
            echo "Build and tests passed successfully!"
            script {
                if (env.CHANGE_ID) {
                    // Comment on PR if this is a PR build
                    echo "Tests passed for PR #${env.CHANGE_ID}"
                }
            }
        }

        failure {
            echo "Build or tests failed!"
            script {
                // Send notification on failure (configure email/slack as needed)
                emailext(
                    subject: "FAILED: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]'",
                    body: """
                        <p>Build failed: ${env.JOB_NAME} [${env.BUILD_NUMBER}]</p>
                        <p>Check console output at: <a href='${env.BUILD_URL}'>${env.BUILD_URL}</a></p>
                        <p>Extent Report: <a href='${env.BUILD_URL}Extent_20Test_20Report/'>View Report</a></p>
                    """,
                    recipientProviders: [[$class: 'DevelopersRecipientProvider']],
                    mimeType: 'text/html'
                )
            }
        }

        unstable {
            echo "Build is unstable - some tests may have failed"
        }
    }
}
