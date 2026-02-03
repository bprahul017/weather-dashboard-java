# 🌦️ Real-Time Weather Dashboard (JavaFX)

A desktop application built with **Java 21 + JavaFX** that fetches and displays real-time weather data using the **OpenWeatherMap REST API**.
This project focuses on **API integration, async processing, configuration management, and logging** — not CRUD.

---

## ✨ Features

* JavaFX-based desktop UI
* Real-time weather data via REST API
* Asynchronous API calls (non-blocking UI)
* Environment-based configuration using `.env`
* Centralized config validation (fail-fast)
* Structured logging with SLF4J + Logback
* Clean layered architecture (UI / Service / Config)

---

## 🧱 Tech Stack

* **Java**: 21
* **JavaFX**: 21
* **Build Tool**: Maven
* **HTTP Client**: `java.net.http.HttpClient`
* **JSON Parsing**: Gson
* **Logging**: SLF4J + Logback
* **Env Management**: dotenv-java

---

## 📁 Project Structure

```
weather-dashboard/
 ├── src/main/java/org/example
 │   ├── ui/           → JavaFX controllers
 │   ├── service/      → API communication
 │   ├── util/         → AppConfig, helpers
 │   └── MainApp.java  → Application entry point
 │
 ├── src/main/resources
 │   ├── fxml/          → JavaFX FXML files
 │   └── logback.xml    → Logging configuration
 │
 ├── .env               → Environment variables (NOT committed)
 ├── pom.xml
 └── README.md
```

---

## ⚙️ Prerequisites

Before running the app, make sure you have:

* **JDK 21** installed

  ```bash
  java --version
  ```
* **Maven 3.8+**

  ```bash
  mvn --version
  ```
* Internet connection (for API calls)

---

## 🔑 Environment Setup (`.env`)

This application **will not start** unless required environment variables are present.

### 1️⃣ Create a `.env` file in the project root

```
weather-dashboard/
 └── .env
```

### 2️⃣ Add the following variables

```env
OPEN_WEATHER_API_KEY=your_openweather_api_key_here
OPEN_WEATHER_BASE_URL=https://api.openweathermap.org/data/2.5
```

### Required Variables

| Variable                | Description                               |
|-------------------------| ----------------------------------------- |
| `OPEN_WEATHER_API_KEY`  | Your OpenWeatherMap API key (required)    |
| `OPEN_WEATHER_BASE_URL` | API base URL (optional, default provided) |

> ⚠️ If `OPENWEATHER_API_KEY` is missing, the app **fails at startup** with a clear error message.

---

## 🔐 How to Get a Free API Key

1. Go to 👉 [https://openweathermap.org/api](https://openweathermap.org/api)
2. Sign up for a free account
3. Generate an API key
4. Paste it into your `.env` file

Free tier is enough for development and testing.

---

## ▶️ How to Run the Application

From the project root:

```bash
mvn clean javafx:run
```

If everything is configured correctly, the JavaFX window will launch.

---

## 🧪 Common Startup Errors

### ❌ Missing `.env` or API key

```
IllegalStateException: Missing required environment variable: OPENWEATHER_API_KEY
```

✅ Fix: Create `.env` and add required variables.

---

### ❌ JavaFX not found / wrong Java version

```
Error: JavaFX runtime components are missing
```

✅ Fix: Ensure JDK 21 is installed and Maven is using it.

---

## 📝 Logging

* Logging is handled via **SLF4J + Logback**
* Configured in `src/main/resources/logback.xml`
* Logs include:

    * Application lifecycle
    * API calls
    * Errors and failures

Console logging is enabled by default.
File logging can be added via Logback configuration.

---

## 🚫 What This App Is NOT

* ❌ Not a Spring Boot app
* ❌ Not a web application
* ❌ Not CRUD-focused

This is a **desktop, API-driven JavaFX project** meant to demonstrate intermediate Java skills.

---
