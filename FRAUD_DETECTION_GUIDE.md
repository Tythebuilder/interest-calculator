# Guide: Fraud Detection System Exam Problem

Since your laptop configuration (Java 17, Maven, Docker, Kubernetes, Jenkins) is **permanently set up and 100% complete**, tackling the Fraud Detection System is incredibly easy and just requires new Java code.

Here is the exact, step-by-step procedure of how you will solve the Fraud Detection problem on your laptop, how to show the faculty your outputs, and how long it will take.

---

## ⏱️ Time Estimates

### If you do it completely by yourself:
- **Writing Java & JUnit code:** ~30 to 45 minutes
- **Setting up Maven (pom.xml), Dockerfile, Kubernetes yaml:** ~20 minutes
- **Creating the new Jenkins pipeline & git repo:** ~15 minutes
- **Running & Troubleshooting:** ~15 minutes
- **Total Time:** **1.5 to 2 hours**

### If you do it with me (Antigravity):
Because your laptop is already 100% configured, we skip all the hard setup steps (Jenkins/Docker/K8s config). 
- I will write the Java, JUnit, POM, Docker, and K8s files tailored for Fraud perfectly in 1 prompt (~2 minutes).
- You push to GitHub and run Jenkins (~3 minutes).
- **Total Time:** **Under 5 minutes.**

---

## 🛠️ Step-by-Step Procedure

### Step 1: Create the Folder & Project Files
Create a new folder named `fraud-detection` on your Desktop. Inside that folder, you need exactly **6 files**. (If you use me, I will generate these instantly):

1. **`pom.xml`**: Exactly the same as your Interest Calculator one, but change the `<artifactId>` to `fraud-detection`.
2. **`FraudDetection.java`**: The core logic (e.g., a method that tests if a transaction amount is > $10,000 or from a high-risk country, and flags it as a Fraudulent transaction).
3. **`FraudDetectionTest.java`**: The JUnit tests feeding dummy normal and dummy fraudulent transactions to the code to prove it catches them.
4. **`Dockerfile`**: Exactly the same as the Interest Calculator one, just copy the `fraud-detection-1.0.jar` instead.
5. **`deployment.yaml`**: Exactly the same, just replace `interest-calculator` with `fraud-detection`.
6. **`Jenkinsfile`**: Exactly the same, just replace the GitHub repo link and Docker image name.

### Step 2: Push to GitHub
1. Go to GitHub and create a new public repo called `fraud-detection`.
2. Open PowerShell in your `fraud-detection` folder and run:
   ```powershell
   git init
   git add .
   git commit -m "Initial commit fraud detection"
   git branch -M main
   git remote add origin https://github.com/Tythebuilder/fraud-detection.git
   git push -u origin main
   ```

### Step 3: Run the Jenkins Pipeline
1. Go to `localhost:8080` (Jenkins is already set up and has your Docker credentials!).
2. Click **New Item** -> Name it `Fraud-Detection-CICD` -> Select **Pipeline**.
3. Paste in your `Jenkinsfile` code.
4. Click **Build Now**!

---

## 👨‍🏫 How to Report Your Output Status to Faculty

Your faculty asks to see **4 specific outputs**. Here is exactly how you show them on your laptop during the viva/demo for the Fraud Detection problem:

### 1. Show Java Program Execution
- **How to show it:** Open PowerShell, navigate to your new project folder, and run:
  ```powershell
  mvn clean package
  java -cp target/fraud-detection-1.0.jar com.demo.FraudDetection
  ```
- **What to say:** *"Sir/Ma'am, here is the core logic. As you can see, when I run the Java app, it successfully processes the example transaction and accurately flags it as fraudulent."*

### 2. Show JUnit Testing
- **How to show it:** In the same PowerShell, run:
  ```powershell
  mvn test
  ```
- **What to say:** *"Here is the Maven Surefire report showing that all of my test cases for detection scenarios (normal tx, high-amount fraud, weird geography fraud) passed successfully."*

### 3. Show CI/CD Pipeline
- **How to show it:** Open your browser to Jenkins (`localhost:8080`), open your `Fraud-Detection-CICD` pipeline, and show them the **Stage View** with all the green boxes.
- **What to say:** *"Here is my fully automated Jenkins Pipeline. It automatically pulls my code from GitHub, builds it with Maven, runs the fraud JUnit tests, builds the Docker image, and pushes it to DockerHub automatically."*

### 4. Show Docker / Kubernetes Deployment
- **How to show it:** Show them your DockerHub profile in the browser (they will see the new image). Then open PowerShell and run:
  ```powershell
  kubectl get pods
  kubectl get svc
  ```
- **What to say:** *"The pipeline successfully pushed the image to my public DockerHub. Finally, Kubernetes pulled that image, deployed it across 2 replicated Pods, and exposed it on a NodePort, rendering the fraud detection service live."*
