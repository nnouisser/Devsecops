<div align="center">

# 🔐 DevSecOps Pipeline

### Secure CI/CD, Container Scanning & Observability for a Spring Boot Application

[![CI/CD](https://github.com/nnouisser/Devsecops/actions/workflows/ci.yml/badge.svg)](https://github.com/nnouisser/Devsecops/actions)
![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?logo=githubactions&logoColor=white)
![SonarCloud](https://img.shields.io/badge/SonarCloud-F3702A?logo=sonarcloud&logoColor=white)
![Trivy](https://img.shields.io/badge/Trivy-1904DA?logo=aqua&logoColor=white)
![Prometheus](https://img.shields.io/badge/Prometheus-E6522C?logo=prometheus&logoColor=white)
![Grafana](https://img.shields.io/badge/Grafana-F46800?logo=grafana&logoColor=white)

</div>

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Key Features](#-key-features)
- [Architecture](#-architecture)
- [Pipeline Stages](#-pipeline-stages)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [CI/CD Configuration](#-cicd-configuration)
- [Monitoring](#-monitoring)
- [Hands-on Work (TP1 → TP4)](#-hands-on-work-tp1--tp4)
- [Learning Outcomes](#-learning-outcomes)
- [Roadmap](#-roadmap)
- [Author](#-author)

---

## 📌 Overview

This project demonstrates a complete **DevSecOps workflow** applied to a **Java Spring Boot** application. Security is integrated at every stage of the software delivery lifecycle (**Shift-Left Security**), from source code to a monitored, containerized deployment.

The project was built through four progressive practical assignments covering CI/CD automation, secret detection, container vulnerability scanning, static code analysis, and application observability.

## ✨ Key Features

| | Feature | Tool |
|---|---|---|
| ⚙️ | Automated build and delivery | Maven, GitHub Actions |
| 🔑 | Secret and credential detection | Gitleaks |
| 🔍 | Static code quality and security analysis | SonarCloud |
| 🐳 | Containerization and image publishing | Docker, Docker Hub |
| 🛡️ | Container image vulnerability scanning (HIGH / CRITICAL) | Trivy |
| 📊 | Metrics collection and visualization | Actuator, Micrometer, Prometheus, Grafana |

## 🏗️ Architecture

```mermaid
flowchart TD
    A[Java Spring Boot Application] --> B[Git / GitHub]
    B --> C[GitHub Actions]

    C --> D[Gitleaks<br/>Secret Detection]
    C --> E[SonarCloud<br/>Code Analysis]
    C --> F[Maven<br/>Build & Test]

    D --> G[Docker Build]
    E --> G
    F --> G

    G --> H[Trivy<br/>Image Scan]
    H --> I[Docker Hub]
    I --> J[Application Image]

    J --> K[Monitoring Stack]
    K --> L[Prometheus]
    K --> M[Grafana]
```

## 🔄 Pipeline Stages

1. **Checkout and build**: the source code is retrieved and built with Maven.
2. **Secret scanning (Gitleaks)**: the pipeline **fails** if credentials or tokens are detected, and a report is uploaded as a GitHub Actions artifact.
3. **Code analysis (SonarCloud)**: evaluates Security, Reliability and Maintainability, and applies Quality Gate conditions.
4. **Docker image build**: the application is packaged into a container image.
5. **Vulnerability scan (Trivy)**: scans the image for **HIGH** and **CRITICAL** vulnerabilities and uploads the report.
6. **Publish**: the image is pushed to Docker Hub.

## 🧰 Tech Stack

| Category | Technologies |
|---|---|
| Programming | Java |
| Framework | Spring Boot |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| CI/CD | GitHub Actions |
| Containerization | Docker, Docker Compose |
| Container Registry | Docker Hub |
| Secret Detection | Gitleaks |
| Vulnerability Scanning | Trivy |
| Code Quality & Security | SonarCloud |
| Monitoring | Prometheus, Grafana |
| Application Metrics | Spring Boot Actuator, Micrometer |

## 📂 Project Structure

```text
Devsecops/
├── .github/
│   └── workflows/          # GitHub Actions CI/CD pipeline
├── monitoring/
│   ├── docker-compose.yml  # Prometheus + Grafana stack
│   └── prometheus.yml      # Prometheus scrape configuration
├── src/                    # Spring Boot application source code
├── Dockerfile              # Container image definition
├── pom.xml                 # Maven configuration
└── README.md
```

> Adjust this tree if your repository layout differs.

## 🚀 Getting Started

### Prerequisites

- Java (JDK)
- Maven
- Git
- Docker Desktop

### 1. Clone the repository

```bash
git clone https://github.com/nnouisser/Devsecops.git
cd Devsecops
```

### 2. Build the application

```bash
mvn clean package
```

### 3. Run the application

```bash
mvn spring-boot:run
```

The application is available at **http://localhost:8080**.

### 4. Check the exposed metrics

```text
http://localhost:8080/actuator/prometheus
```

### 5. (Optional) Run with Docker

```bash
docker build -t devsecops-app .
docker run -p 8080:8080 devsecops-app
```

## ⚙️ CI/CD Configuration

The pipeline relies on **GitHub repository secrets**. Add them under
**Settings → Secrets and variables → Actions**:

| Secret | Purpose |
|---|---|
| `DOCKERHUB_USERNAME` | Docker Hub account used to publish the image |
| `DOCKERHUB_TOKEN` | Docker Hub access token |
| `SONAR_TOKEN` | SonarCloud authentication token |

> Secret names may differ depending on your workflow file. Never commit credentials to the repository.

## 📊 Monitoring

Make sure the Spring Boot application is running, then start the monitoring stack:

```bash
cd monitoring
docker compose up -d
```

| Service | URL | Notes |
|---|---|---|
| Prometheus | http://localhost:9090 | Scrapes `/actuator/prometheus` |
| Grafana | http://localhost:3001 | Default login: `admin` / `admin` |

### Grafana setup

1. Add a **Prometheus** data source with the URL `http://prometheus:9090`.
2. Import the **Spring Boot dashboard** with ID **`11378`**.
3. Visualize JVM memory, CPU usage, HTTP requests, threads and garbage collection.

> ⚠️ Change the default Grafana credentials outside of a local/demo environment.

<!-- Add screenshots here
![Grafana Dashboard](docs/images/grafana-dashboard.png)
![SonarCloud Report](docs/images/sonarcloud.png)
![GitHub Actions Pipeline](docs/images/pipeline.png)
-->

## 🧪 Hands-on Work (TP1 → TP4)

<details>
<summary><b>TP1 – CI/CD Pipeline and Docker</b></summary>

**Objective:** build and containerize a Spring Boot application and automate its build.

- Created the GitHub repository and managed versioning with Git.
- Built and tested the application locally with Maven.
- Created, ran and published a Docker image to Docker Hub.
- Configured GitHub Actions and repository secrets for Docker Hub authentication.

**Tools:** Java, Spring Boot, Maven, Git, GitHub, GitHub Actions, Docker, Docker Hub.
</details>

<details>
<summary><b>TP2 – Pipeline Security with Gitleaks and Trivy</b></summary>

**Objective:** integrate automated security checks into the pipeline.

- Integrated Gitleaks and validated detection with a fake token (pipeline fails as expected).
- Uploaded the Gitleaks report as a GitHub Actions artifact.
- Integrated Trivy to scan the Docker image for HIGH and CRITICAL vulnerabilities.
- Uploaded scan reports and published the image.

**Tools:** Gitleaks, Trivy, GitHub Actions, Docker.
</details>

<details>
<summary><b>TP3 – Code Quality and Security Analysis with SonarCloud</b></summary>

**Objective:** analyze source code quality, reliability and security.

- Connected SonarCloud to the repository and configured the project.
- Generated a token and stored it as a GitHub Actions secret.
- Integrated the analysis into the CI/CD workflow.
- Reviewed Security, Reliability and Maintainability metrics and Quality Gate conditions.

**Tools:** SonarCloud, GitHub, GitHub Actions.
</details>

<details>
<summary><b>TP4 – Application Monitoring with Prometheus and Grafana</b></summary>

**Objective:** monitor the application and visualize performance metrics.

- Integrated Spring Boot Actuator and the Micrometer Prometheus registry.
- Exposed metrics on `/actuator/prometheus`.
- Configured Prometheus (`prometheus.yml`) and deployed Prometheus + Grafana with Docker Compose.
- Imported the Spring Boot dashboard (ID 11378) in Grafana.

**Tools:** Spring Boot Actuator, Micrometer, Prometheus, Grafana, Docker Compose.
</details>

## 🎓 Learning Outcomes

- Implementing end-to-end CI/CD workflows.
- Applying **Shift-Left Security** principles.
- Detecting exposed secrets and container vulnerabilities.
- Performing static code analysis with Quality Gates.
- Managing Docker images and multi-container environments.
- Monitoring application performance and health.

## 🗺️ Roadmap

- [ ] Add unit and integration tests with coverage reporting in SonarCloud
- [ ] Add dependency scanning (e.g. OWASP Dependency-Check)
- [ ] Add alerting rules (Prometheus Alertmanager)
- [ ] Deploy automatically to a cloud or Kubernetes environment
- [ ] Add DAST scanning (e.g. OWASP ZAP)

## 👤 Author

**nnouisser**
GitHub: [@nnouisser](https://github.com/nnouisser)

> Academic / hands-on DevSecOps project.

---

<div align="center">

⭐ If you found this project useful, consider giving it a star!

</div>
