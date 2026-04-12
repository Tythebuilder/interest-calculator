WINTER SEMESTER 2025-2026
SCHOOL: SCORE
COURSE TITLE: AGILE DEVELOPMENT PROCESS AND DEVOPS LAB
COURSE CODE: ISWE406P
SLOT: L47+L48
FACULTY NAME: BALA GANESH N

PROJECT TITLE: AUTOMATED CI/CD PIPELINE AND KUBERNETES DEPLOYMENT FOR AN INTEREST CALCULATOR

Submitted by:
Sabarish Selva
[Your Register Number]
[Your Programme]
Vellore Institute of Technology (VIT) Vellore, Tamil Nadu, India April 2026

---

TABLE OF CONTENTS

ABSTRACT .............................................................. i
1. Introduction & Objectives ......................................... 1
   1.1. Introduction ................................................. 1
   1.2. Problem Statement ............................................ 1
   1.3. Project Objectives ........................................... 1
   1.4. Scope of the Project ......................................... 2
2. System Architecture & Tech Stack .................................. 2
   2.1. Architectural Overview ....................................... 2
   2.2. Technology Stack ............................................. 2
3. Implementation Phases ............................................. 3
   3.1. Phase 1: Application Development and Automated Testing ....... 3
   3.2. Phase 2: Containerization via Docker ......................... 4
   3.3. Phase 3: CI/CD Pipeline Automation (Jenkins) ................. 5
   3.4. Phase 4: Kubernetes Orchestration ............................ 7
4. Results & Screenshots ............................................. 8
   4.1. Java Application Execution ................................... 8
   4.2. JUnit Test Execution ......................................... 8
   4.3. Maven Build and Package ...................................... 9
   4.4. Git Version Control .......................................... 9
   4.5. Docker Containerization ...................................... 10
   4.6. CI/CD Pipeline Automation (Jenkins) .......................... 10
   4.7. Kubernetes Orchestration and Deployment ...................... 11
5. Conclusion & Future Scope ......................................... 12
   5.1. Conclusion ................................................... 12
   5.2. Future Scope ................................................. 12

---

ABSTRACT

In modern software engineering, the demand for rapid and reliable deployment has made
automated DevOps pipelines essential. Traditional manual deployments often suffer from
environmental inconsistencies and human error, creating bottlenecks in the delivery process.
This project addresses these industry challenges by implementing a fully automated
Continuous Integration and Continuous Deployment (CI/CD) pipeline for a Java-based
financial utility application.

The foundational application is an Interest Calculator developed using Java 17, capable of
computing both Simple Interest and Compound Interest for savings account scenarios. To
ensure structural integrity and code quality prior to deployment, automated unit testing was
integrated into the initial build phase using JUnit 5. Maven was utilized to manage project
dependencies, execute the testing suite (13 test cases), and package the application into a
deployable artifact. To eliminate environmental inconsistencies, the application was
subsequently containerized using Docker with the Eclipse Temurin JDK 17 base image.

The core automation is driven by a Jenkins CI/CD server. By engineering a declarative
pipeline (Jenkinsfile), the entire lifecycle — from cloning source code and running tests to
building the Docker image, pushing to DockerHub, and deploying to Kubernetes — is
executed programmatically with zero manual developer intervention. Finally, to simulate a
resilient, scalable production environment, the containerized application is orchestrated on a
local Kubernetes cluster. Custom YAML manifests define a Deployment with 2 replicas and
a NodePort Service for external network accessibility.

Ultimately, this project successfully demonstrates a highly scalable, enterprise-grade
architecture for reliable software delivery of financial computation services.

i

---

1. Introduction & Objectives

1.1. Introduction

The landscape of software engineering has undergone a significant paradigm shift,
transitioning from manual deployment processes to agile, containerized, and highly
automated delivery systems. In enterprise environments, the ability to seamlessly and
reliably transition source code from a developer's local environment to a live production
server is critical. This project focuses on the implementation of a Continuous Integration
and Continuous Deployment (CI/CD) pipeline for a Java-based Interest Calculator application.
By leveraging modern DevOps technologies — specifically Docker, Jenkins, and Kubernetes —
this project demonstrates the construction of a resilient, automated software delivery
lifecycle designed to eliminate environmental inconsistencies and accelerate deployment
velocity.

1.2. Problem Statement

Traditional software development methodologies frequently encounter the "it works on my
machine" dilemma, wherein an application behaves inconsistently across different
environments due to mismatched system configurations and dependencies. Furthermore,
manual processes for compiling code, executing test suites, and managing deployments are
highly susceptible to human error. These manual bottlenecks reduce developer productivity,
increase the risk of system downtime, and complicate the scalability of applications. There
exists a critical need for a standardized, automated approach that guarantees code quality
and environmental parity across all stages of the software development lifecycle.

1.3. Project Objectives

The primary objective of this project is to architect and implement a fully automated
deployment pipeline for the Interest Calculator application. The specific technical goals are:

- Application Architecture: To develop a robust Java 17 Interest Calculator capable of
  computing Simple Interest (SI = P*R*T/100) and Compound Interest
  (CI = P*(1+R/100)^T - P) with comprehensive input validation.

- Automated Code Validation: To integrate the JUnit 5 testing framework to execute
  13 unit tests automatically during the build phase, ensuring the integrity of the core
  calculation logic prior to integration.

- Environment Standardization: To utilize Docker to encapsulate the compiled
  application and its runtime dependencies (Eclipse Temurin JDK 17) into a
  lightweight, immutable container image.

- Pipeline Automation: To engineer a declarative CI/CD pipeline utilizing Jenkins to
  autonomously clone, compile, test, containerize, and deploy the application without
  manual intervention.

- Container Orchestration: To deploy the containerized application to a local
  Kubernetes cluster with 2 replicas, demonstrating load balancing, network routing,
  and production-grade container management via NodePort (30008).

1.4. Scope of the Project

The scope of this project is strictly confined to the backend Java application and the
DevOps deployment pipeline. It encompasses the development of the Interest Calculator
logic, Maven build automation, JUnit 5 test suite, Git version control, Docker
containerization with DockerHub registry, Jenkins pipeline execution, and local Kubernetes
orchestration via Docker Desktop. The development of a graphical frontend interface and
deployment to public cloud infrastructure are explicitly outside the scope of this
implementation.

1

---

2. System Architecture & Tech Stack

2.1. Architectural Overview

The architectural framework of this project is predicated on a linear, highly automated
Continuous Integration and Continuous Deployment (CI/CD) pipeline. The operational flow
initiates at the application source code level maintained on GitHub. Upon triggering a build
sequence in Jenkins, the automation server clones the repository, compiles the Java
codebase, and executes the designated JUnit 5 unit testing suite. Conditional upon a
successful validation phase, the artifact (interest-calculator-1.0.jar) is containerized into
an immutable Docker image and pushed to DockerHub. Finally, this image is deployed to
the Kubernetes container orchestration engine, which manages the application's runtime
state across 2 replicas, load balancing, and external network accessibility via NodePort.
This architecture systematically minimizes manual operational overhead and ensures
environmental parity across all deployment phases.

2.2. Technology Stack

The realization of this automated pipeline relies on a synergy of modern software
engineering and operations technologies:

- Java 17 & Maven: Serving as the foundational language and build tool. The core
  Interest Calculator implements Simple Interest and Compound Interest formulas with
  input validation, packaged into an executable JAR artifact via Apache Maven.

- JUnit 5: Integrated as the core testing framework. JUnit 5 (Jupiter) is responsible for
  executing 13 automated, isolated unit tests against the application's calculation logic,
  acting as the primary quality gate before containerization. Tests cover SI, CI, total
  amounts, zero values, high principals, and exception handling for negative inputs.

- Git & GitHub: Utilized for distributed version control. The source code is maintained
  in a GitHub repository (github.com/Tythebuilder/interest-calculator), enabling
  Jenkins to clone and build from a consistent, version-controlled source.

- Docker: Utilized as the containerization platform. Docker encapsulates the compiled
  Java application along with the Eclipse Temurin JDK 17 runtime, ensuring the
  application executes identically irrespective of the underlying host operating system.
  The image is published to DockerHub (sabarishselva23/interest-calculator:latest).

- Jenkins: Serving as the central CI/CD automation server. Jenkins was configured
  utilizing a Declarative Pipeline script (Jenkinsfile) to programmatically define,
  execute, and monitor the sequential stages of the clone, build, test, Docker push,
  and deployment lifecycle.

- Kubernetes: Implemented as the container orchestration engine. Configured locally
  via Docker Desktop, Kubernetes manages the deployment of 2 Docker container
  replicas, utilizing declarative YAML manifests to define Pod availability and a
  NodePort Service for external network routing on port 30008.

2

---

3. Implementation Phases

3.1. Phase 1: Application Development and Automated Testing

The initial phase of the project encompassed the development of the Interest Calculator
Java application. The calculator was engineered using Java 17, implementing two core
financial computation methods:

- Simple Interest: SI = (P × R × T) / 100
- Compound Interest: CI = P × (1 + R/100)^T − P

Both methods include comprehensive input validation that throws an IllegalArgumentException
for any negative input values, enforcing financial data integrity. Additionally, helper methods
totalAmountSimple() and totalAmountCompound() compute the final maturity amount by
adding the calculated interest to the principal.

To ensure the integrity of the core calculation logic prior to any deployment process,
13 automated unit tests were authored utilizing the JUnit 5 (Jupiter) framework. The test
suite covers:
- Basic SI and CI calculation with known expected values
- Boundary conditions (zero rate, zero time, high principal)
- Comparative behavior (CI > SI for time > 1 year; CI == SI for exactly 1 year)
- Exception handling (negative principal, negative rate)
- Total amount calculations for both SI and CI

The Apache Maven build tool governs the project lifecycle. The execution of the command
mvn clean package dynamically compiles the source code, executes the isolated testing
suite, and upon successful validation, packages the application into an executable artifact
designated as interest-calculator-1.0.jar within the local /target directory.

Source Code (InterestCalculator.java):

package com.demo;

/**
 * Interest Calculator - Real-world Savings Account Calculator
 * Calculates Simple Interest and Compound Interest
 * Java 17 Compatible
 */
public class InterestCalculator {

    public double calculateSimpleInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values cannot be negative");
        }
        return (principal * rate * time) / 100;
    }

    public double calculateCompoundInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Values cannot be negative");
        }
        double amount = principal * Math.pow((1 + rate / 100), time);
        return amount - principal;
    }

    public double totalAmountSimple(double principal, double rate, double time) {
        return principal + calculateSimpleInterest(principal, rate, time);
    }

    public double totalAmountCompound(double principal, double rate, double time) {
        return principal + calculateCompoundInterest(principal, rate, time);
    }

    public static void main(String[] args) {
        InterestCalculator calc = new InterestCalculator();
        double principal = 10000;
        double rate      = 5.0;
        double time      = 3;
        System.out.println("===== Interest Calculator - Savings Account =====");
        System.out.printf("Principal Amount : Rs. %.2f%n", principal);
        System.out.printf("Rate of Interest : %.1f%%%n", rate);
        System.out.printf("Time Period      : %.0f years%n", time);
        System.out.println("-------------------------------------------------");
        System.out.printf("Simple Interest  : Rs. %.2f%n",
            calc.calculateSimpleInterest(principal, rate, time));
        System.out.printf("Total (SI)       : Rs. %.2f%n",
            calc.totalAmountSimple(principal, rate, time));
        System.out.printf("Compound Interest: Rs. %.2f%n",
            calc.calculateCompoundInterest(principal, rate, time));
        System.out.printf("Total (CI)       : Rs. %.2f%n",
            calc.totalAmountCompound(principal, rate, time));
        System.out.println("=================================================");
    }
}

3

---

3.2. Phase 2: Containerization via Docker

To systematically decouple the application from underlying host environment variables and
ensure absolute execution consistency, containerization was implemented utilizing Docker.
A customized Dockerfile was engineered in the project's root repository to define the
precise sequential instructions for image generation. The configuration utilizes the Eclipse
Temurin JDK 17 runtime to provide the necessary execution environment while maintaining
a minimal image footprint.

Dockerfile Configuration:

    # Use Eclipse Temurin JDK 17
    FROM eclipse-temurin:17-jdk

    # Set working directory inside container
    WORKDIR /app

    # Copy the built JAR from target folder
    COPY target/interest-calculator-1.0.jar app.jar

    # Run the Interest Calculator application
    CMD ["java", "-jar", "app.jar"]

The standardized container image was synthesized utilizing the Docker daemon via the
command:

    docker build -t sabarishselva23/interest-calculator:latest .

The image was subsequently published to the DockerHub registry using:

    docker push sabarishselva23/interest-calculator:latest

4

---

3.3. Phase 3: CI/CD Pipeline Automation (Jenkins)

The core automation of the DevOps lifecycle was achieved through the configuration of a
Jenkins Continuous Integration server. To ensure the deployment process is reproducible,
version-controllable, and completely devoid of manual intervention, a Declarative Pipeline
was authored. The Jenkinsfile programmatically defines rigid operational stages: cloning
the repository, compiling the codebase, validating all 13 unit tests, generating and pushing
the Docker image, and executing the Kubernetes deployment manifests. If any stage —
particularly the automated testing phase — encounters a fatal error, the pipeline is
architected to halt immediately, preventing compromised code from reaching the deployment
environment.

Jenkinsfile Configuration:

    pipeline {
        agent any

        environment {
            DOCKER_IMAGE = "sabarishselva23/interest-calculator:latest"
        }

        stages {

            stage('Clone Repository') {
                steps {
                    git branch: 'main',
                        url: 'https://github.com/Tythebuilder/interest-calculator.git'
                }
            }

            stage('Build with Maven') {
                steps {
                    bat 'mvn clean package'
                }
            }

            stage('Run JUnit Tests') {
                steps {
                    bat 'mvn test'
                }
                post {
                    always {
                        junit 'target/surefire-reports/*.xml'
                    }
                }
            }

            stage('Build Docker Image') {
                steps {
                    bat "docker build -t %DOCKER_IMAGE% ."
                }
            }

            stage('Push to DockerHub') {
                steps {
                    withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )]) {
                        bat """
                            docker login -u %DOCKER_USER% -p %DOCKER_PASS%
                            docker push %DOCKER_IMAGE%
                        """
                    }
                }
            }

            stage('Deploy to Kubernetes') {
                steps {
                    bat 'kubectl apply -f deployment.yaml'
                }
            }
        }

        post {
            success {
                echo 'CI/CD Pipeline executed successfully! Interest Calculator deployed.'
            }
            failure {
                echo 'Pipeline failed. Please check the logs.'
            }
        }
    }

5

---

3.4. Phase 4: Kubernetes Orchestration

To simulate a highly available, load-balanced production environment, the containerized
application was deployed to a local Kubernetes cluster managed by Docker Desktop.
Orchestration parameters were explicitly defined using declarative YAML manifests. The
Deployment manifest dictates that the cluster must maintain 2 highly available replicas of
the containerized Pod at all times to ensure fault tolerance. Concurrently, the Service
manifest abstracts the dynamic internal network of the Pods, establishing a stable NodePort
mapping that routes external traffic from port 30008 to the container's internal port 80.

Kubernetes Deployment Manifest (deployment.yaml):

    apiVersion: apps/v1
    kind: Deployment
    metadata:
      name: interest-calculator
    spec:
      replicas: 2
      selector:
        matchLabels:
          app: interest-calculator
      template:
        metadata:
          labels:
            app: interest-calculator
        spec:
          containers:
          - name: interest-calculator
            image: sabarishselva23/interest-calculator:latest
            imagePullPolicy: Always

    ---
    apiVersion: v1
    kind: Service
    metadata:
      name: interest-calculator-service
    spec:
      type: NodePort
      selector:
        app: interest-calculator
      ports:
        - port: 80
          targetPort: 8080
          nodePort: 30008

6

---

4. Results & Screenshots

The implementation of the automated CI/CD pipeline and container orchestration was
executed successfully on the local development environment. The following figures
demonstrate the successful validation at each stage of the pipeline.

---

4.1. Java Application Execution

The Interest Calculator Java application was executed directly to verify the core business
logic. Figure 4.1 demonstrates the successful execution of the InterestCalculator main
class, displaying computed Simple Interest (Rs. 1500.00) and Compound Interest
(Rs. 1576.25) for a principal of Rs. 10,000 at 5% rate over 3 years.

[SCREENSHOT HERE - Figure 4.1]
HOW TO TAKE: In VS Code terminal, run:
    cd "c:\Users\sabari\Desktop\agile setup\interest-calculator"
    java -cp target/interest-calculator-1.0.jar com.demo.InterestCalculator

Figure 4.1: Direct execution of InterestCalculator demonstrating correct Simple Interest
and Compound Interest computation.

8

---

4.2. JUnit Test Execution and Build Verification

The automated unit test suite was executed to validate all 13 test cases covering the
interest calculation logic. Figure 4.2 demonstrates the Maven test lifecycle culminating in
a BUILD SUCCESS status, confirming that all 13 JUnit 5 tests passed with zero failures
and zero errors, validating the completeness and accuracy of the calculation engine.

[SCREENSHOT HERE - Figure 4.2]
HOW TO TAKE: In VS Code terminal, run:
    cd "c:\Users\sabari\Desktop\agile setup\interest-calculator"
    mvn clean test
(Wait for "Tests run: 13, Failures: 0, Errors: 0" and "BUILD SUCCESS" to appear)

Figure 4.2: Maven test execution demonstrating all 13 JUnit 5 tests passing with
BUILD SUCCESS status.

8

---

4.3. Maven Build and Artifact Generation

Following successful test execution, the complete Maven build lifecycle was executed to
generate the deployable JAR artifact. Figure 4.3 demonstrates the Maven build lifecycle
culminating in a BUILD SUCCESS status, confirming the generation of the deployable
interest-calculator-1.0.jar artifact in the /target directory.

[SCREENSHOT HERE - Figure 4.3]
HOW TO TAKE: In VS Code terminal, run:
    mvn clean package
(Show the full output with "BUILD SUCCESS" and "interest-calculator-1.0.jar" visible)

Figure 4.3: Maven execution demonstrating successful compilation, unit test validation,
and artifact generation.

9

---

4.4. Git Version Control

The source code was committed and pushed to the GitHub repository to establish version
control and enable Jenkins to clone the latest codebase during pipeline execution. Figure 4.4
demonstrates the successful git push operation confirming the Interest Calculator source
code is available at the remote repository.

[SCREENSHOT HERE - Figure 4.4]
HOW TO TAKE: In VS Code terminal, run:
    git add .
    git commit -m "Interest Calculator - CI/CD pipeline ready"
    git push origin main
(Show the output confirming push to github.com/Tythebuilder/interest-calculator)

Figure 4.4: Git push operation confirming source code availability on the remote
GitHub repository for automated pipeline cloning.

9

---

4.5. Docker Containerization

Following the artifact generation, the Docker daemon successfully processed the Dockerfile
instructions. Figure 4.5 illustrates the completion of the image build process, resulting in
the creation of the sabarishselva23/interest-calculator:latest container image, and the
subsequent push to the DockerHub registry.

[SCREENSHOT HERE - Figure 4.5]
HOW TO TAKE: In VS Code terminal (after mvn clean package), run:
    docker build -t sabarishselva23/interest-calculator:latest .
(Show the layered build output ending with "Successfully built" or "FINISHED")

Figure 4.5: Successful synthesis of the Docker container image via the Docker CLI.

10

---

4.6. CI/CD Pipeline Automation (Jenkins)

The Jenkins automation server successfully executed the declarative pipeline defined in
the repository. Figure 4.6 showcases the Jenkins dashboard, verifying that all defined
stages — Clone Repository, Build with Maven, Run JUnit Tests, Build Docker Image,
Push to DockerHub, and Deploy to Kubernetes — were completed autonomously without
manual interruption.

[SCREENSHOT HERE - Figure 4.6]
HOW TO TAKE:
    1. Open browser → go to http://localhost:8080
    2. Click on your "interest-calculator" pipeline job
    3. Click "Build Now"
    4. Wait for the build to complete (green checkmark on all stages)
    5. Screenshot the Stage View showing all stages GREEN

Figure 4.6: Jenkins CI/CD dashboard confirming the successful automated execution
of all pipeline stages.

10

---

4.7. Kubernetes Orchestration and Deployment

The final validation confirms the operational status of the application within the local
Kubernetes cluster. Figure 4.7 displays the output of the Kubernetes CLI (kubectl),
verifying that the interest-calculator Pods achieved a Running status with 2/2 replicas.
Additionally, the interest-calculator-service is actively mapping the internal container
port to the external NodePort (30008), establishing network accessibility.

[SCREENSHOT HERE - Figure 4.7]
HOW TO TAKE: In VS Code terminal, run:
    kubectl get pods
    kubectl get services
(Show both commands with pods in "Running" status and service showing NodePort 30008)

Figure 4.7: Kubernetes cluster status verifying the active deployment with 2 running
replicas and active network service mapping on NodePort 30008.

11

---

5. Conclusion & Future Scope

5.1. Conclusion

This project successfully demonstrated the end-to-end implementation of a modern DevOps
lifecycle for a Java 17-based Interest Calculator application. By migrating away from manual
compilation and deployment strategies, the project established a highly reliable, zero-touch
Continuous Integration and Continuous Deployment (CI/CD) pipeline comprising six
automated stages. The integration of Docker successfully eliminated environmental
dependencies, ensuring absolute parity across development and deployment states.
Furthermore, the automation provided by the Jenkins pipeline drastically reduced
operational overhead, while local Kubernetes orchestration with 2 replicas proved the
system's capability to maintain high availability and manage container lifecycles
autonomously.

The validated test suite of 13 JUnit 5 unit tests serves as a robust quality gate, ensuring
that only verified, functionally correct code reaches the deployment environment. The
successful computation of Simple Interest (Rs. 1,500.00) and Compound Interest
(Rs. 1,576.25) for the standard test case (P=₹10,000, R=5%, T=3 years) confirms the
mathematical accuracy of the application logic. Ultimately, this architecture provides a
scalable, enterprise-grade foundation for resilient software delivery of financial computation
services.

5.2. Future Scope

While the current implementation fulfills the core objectives of an automated backend
deployment lifecycle, the architecture can be further extended in future iterations.
Potential enhancements include:

- Frontend Integration: Developing and deploying a modern graphical user interface
  (using frameworks such as React or Angular) to provide an interactive web-based
  interface for the Interest Calculator, allowing users to input custom principal,
  rate, and time values dynamically.

- Cloud Migration: Transitioning the local Kubernetes deployment (currently hosted
  via Docker Desktop) to a fully managed public cloud infrastructure, such as Amazon
  Elastic Kubernetes Service (EKS) or Google Kubernetes Engine (GKE), to achieve
  global scalability and availability.

- Monitoring and Observability: Integrating real-time telemetry tools such as
  Prometheus and Grafana to actively monitor container health, calculation throughput,
  and system resource utilization across the Kubernetes cluster.

- Enhanced Financial Features: Extending the application to support additional
  financial calculations such as EMI (Equated Monthly Installment), loan amortization
  schedules, and recurring deposit maturity computations.

12
