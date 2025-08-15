# Early Disease Prediction System (Java + Spring Boot + MySQL + ML)

A complete, resume-ready project that predicts **Diabetes** and **Heart Disease** risks using a simple
**Logistic Regression** implemented in Java. The app stores **patients** and **prediction history** in **MySQL**
using Spring Data JPA.

## ✨ Highlights
- Java 17 + Spring Boot 3 (Web, Validation, JPA)
- **MySQL** persistence (patients & predictions)
- **Custom ML** in Java (standardization + gradient descent logistic regression)
- REST APIs + Swagger `/swagger`
- Minimal web UI: `http://localhost:8080/index.html`
- Sample CSV datasets load and train at startup

---

## 🗂 Project Structure
```
backend/
  ├─ pom.xml
  ├─ src/main/java/com/example/edps/...
  ├─ src/main/resources/
  │    ├─ application.properties
  │    ├─ datasets/ (sample CSVs)
  │    └─ static/index.html
  ├─ Dockerfile
  └─ docker-compose.yml   # MySQL service for local dev
```

---

## ⚙️ Setup

### 0) Start MySQL (Docker)
```bash
cd backend
docker compose up -d
# MySQL runs on 3306 with db 'edps', user 'edps', password 'edps123'
```

### 1) Configure Spring Boot
Edit `src/main/resources/application.properties` if needed (defaults match docker-compose).

### 2) Build & Run
```bash
cd backend
mvn -q -DskipTests package
java -jar target/edps-0.0.1-SNAPSHOT.jar
```
Server: `http://localhost:8080` (Swagger at `/swagger`)

---

## 🧪 Try the APIs

### Create a patient
```
POST /api/patients
Content-Type: application/json
{
  "name": "Chandana",
  "age": 45,
  "gender": "F"
}
```
→ returns patient with `id`

### Predict (Diabetes) and store history
```
POST /api/predict/diabetes?patientId=1
{
  "pregnancies": 2,
  "glucose": 120,
  "bloodPressure": 70,
  "skinThickness": 20,
  "insulin": 85,
  "bmi": 28.5,
  "diabetesPedigreeFunction": 0.35,
  "age": 45
}
```

### Predict (Heart) and store history
```
POST /api/predict/heart?patientId=1
{
  "age": 54,
  "sex": 1,
  "cp": 0,
  "trestbps": 130,
  "chol": 246,
  "fbs": 0,
  "restecg": 1,
  "thalach": 150,
  "exang": 0,
  "oldpeak": 0.5,
  "slope": 2,
  "ca": 0,
  "thal": 2
}
```

### List prediction history
```
GET /api/predictions
GET /api/predictions?patientId=1
```

---

## 🐳 Docker (App)
```bash
cd backend
docker build -t edps-app:latest .
docker run --rm -p 8080:8080 --env SPRING_DATASOURCE_URL="jdbc:mysql://host.docker.internal:3306/edps" edps-app:latest
```

---

## 📌 Resume Bullet
- Built **Java Spring Boot** ML microservice with **MySQL-backed** patient & prediction storage; implemented **logistic regression** from scratch with feature standardization and exposed **REST/Swagger** APIs + minimal web UI.
