pipeline {
    agent any

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    environment {
        BACKEND_DIR  = 'LearnPath/backend'
        FRONTEND_DIR = 'LearnPath/frontend'
        SELENIUM_DIR = 'selenium-pom-framework'
        CYPRESS_DIR  = 'cypress-e2e'
        JMETER_DIR   = 'jmeter-load-tests'
    }

    stages {
        stage('Checkout Source') {
            steps {
                checkout scm
                echo 'Checked out STQA LearnPath test automation suite'
            }
        }

        stage('Verify Toolchain') {
            steps {
                sh '''
                    BREW_PREFIX=$(/opt/homebrew/bin/brew --prefix 2>/dev/null || /usr/local/bin/brew --prefix)
                    export JAVA_HOME="$BREW_PREFIX/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
                    export PATH="$JAVA_HOME/bin:$BREW_PREFIX/bin:$PATH"
                    java -version
                    mvn -version
                    node -v
                    npm -v
                    jmeter --version
                '''
            }
        }

        stage('Install & Boot LearnPath Stack') {
            steps {
                sh '''
                    BREW_PREFIX=$(/opt/homebrew/bin/brew --prefix 2>/dev/null || /usr/local/bin/brew --prefix)
                    export PATH="$BREW_PREFIX/bin:$PATH"

                    cd "$BACKEND_DIR"
                    [ -f .env ] || cp .env.example .env
                    npm ci --no-audit --no-fund
                    node src/scripts/seedUsers.js || true
                    nohup node src/index.js > ../../backend-ci.log 2>&1 &
                    echo $! > ../../backend-ci.pid

                    cd "../../$FRONTEND_DIR"
                    [ -f .env ] || cp .env.example .env
                    npm ci --no-audit --no-fund
                    nohup npm run dev -- --host 0.0.0.0 --port 5173 > ../../frontend-ci.log 2>&1 &
                    echo $! > ../../frontend-ci.pid

                    for i in $(seq 1 30); do
                      if curl -sf http://localhost:5050/api/health >/dev/null && curl -sf http://localhost:5173 >/dev/null; then
                        echo "LearnPath backend and frontend are healthy"
                        exit 0
                      fi
                      sleep 1
                    done
                    echo "LearnPath services failed to start within timeout"
                    exit 1
                '''
            }
        }

        stage('Selenium POM Suite & Extent Reports') {
            steps {
                sh '''
                    BREW_PREFIX=$(/opt/homebrew/bin/brew --prefix 2>/dev/null || /usr/local/bin/brew --prefix)
                    export JAVA_HOME="$BREW_PREFIX/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
                    export PATH="$JAVA_HOME/bin:$BREW_PREFIX/bin:$PATH"
                    cd "$SELENIUM_DIR"
                    mvn clean test -Dheadless=true -DbaseUrl=http://localhost:5173
                '''
            }
        }

        stage('Cypress E2E Test') {
            steps {
                sh '''
                    BREW_PREFIX=$(/opt/homebrew/bin/brew --prefix 2>/dev/null || /usr/local/bin/brew --prefix)
                    export PATH="$BREW_PREFIX/bin:$PATH"
                    cd "$CYPRESS_DIR"
                    npm ci --no-audit --no-fund
                    npm run cy:run
                '''
            }
        }

        stage('JMeter Load Test Scenarios') {
            steps {
                sh '''
                    BREW_PREFIX=$(/opt/homebrew/bin/brew --prefix 2>/dev/null || /usr/local/bin/brew --prefix)
                    export JAVA_HOME="$BREW_PREFIX/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home"
                    export PATH="$JAVA_HOME/bin:$BREW_PREFIX/bin:$PATH"
                    cd "$JMETER_DIR"
                    rm -rf results && mkdir -p results
                    jmeter -n -t 01_auth_login_load.jmx -l results/01_auth_login_load.jtl -e -o results/01_auth_report
                    jmeter -n -t 02_dashboard_read_stress.jmx -l results/02_dashboard_read_stress.jtl -e -o results/02_dashboard_report
                    jmeter -n -t 03_learning_logs_spike.jmx -l results/03_learning_logs_spike.jtl -e -o results/03_spike_report
                '''
            }
        }
    }

    post {
        always {
            sh '''
                [ -f backend-ci.pid ] && kill $(cat backend-ci.pid) || true
                [ -f frontend-ci.pid ] && kill $(cat frontend-ci.pid) || true
            '''
            junit allowEmptyResults: true, testResults: 'selenium-pom-framework/target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: '''
                selenium-pom-framework/reports/**,
                selenium-pom-framework/screenshots/**,
                selenium-pom-framework/logs/**,
                cypress-e2e/cypress/screenshots/**,
                cypress-e2e/cypress/videos/**,
                jmeter-load-tests/results/**
            '''
        }
    }
}
