# 💧 LeakAlert – Automatic Water Leakage Risk Assessment System

## 📌 Project Overview

**LeakAlert Auto-Risk System** is a Java-based water leakage reporting and risk assessment application developed using JDBC and MySQL.

The system is designed to record water leakage incidents, maintain leakage reports, and automatically classify the risk level based on leakage severity, leakage type, and surrounding traffic density.

It provides a simple menu-driven console interface that allows users to report new leakage incidents, view existing reports, and perform automatic risk analysis.

The main objective of this project is to support efficient water leakage monitoring and help prioritize reported incidents based on their potential risk.

## 🎯 Project Objectives

- Develop a water leakage reporting system using Java.
- Integrate Java with MySQL using JDBC.
- Store and manage leakage incident reports.
- Analyse leakage severity and type.
- Consider traffic density during risk assessment.
- Automatically calculate risk scores.
- Classify leakage incidents into Low, Medium, and High risk levels.
- Support better prioritization of leakage incidents.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| MySQL | Database management |
| JDBC | Database connectivity |
| SQL | Data storage and retrieval |
| Scanner Class | User input handling |
| PreparedStatement | Parameterized SQL queries |
| ResultSet | Retrieving database records |

## ✨ Key Features

### 1. Report Leakage

Allows users to submit a new water leakage report by entering:

- Location
- Leak Type
- Severity (1–5)
- Reported By
- Traffic Density (Low / Medium / High)

The entered information is stored in the MySQL database for future reference.

### 2. View Reports

Displays all previously reported leakage incidents from the database.

The report includes:

- Report ID
- Location
- Leakage Type
- Severity
- Reporter Name
- Traffic Density
- Report Status

### 3. Automatic Risk Analysis

The system automatically evaluates leakage incidents using a rule-based risk scoring algorithm.

The risk score is calculated using three important factors:

- Leakage severity
- Leakage type
- Traffic density

The system assigns a risk level based on the calculated score.

### 4. Risk Classification

Based on the calculated risk score, each leakage incident is classified into one of three categories:

- **HIGH RISK:** Requires higher attention.
- **MEDIUM RISK:** Requires monitoring and appropriate action.
- **LOW RISK:** Represents a comparatively lower-priority incident.

## 🧮 Automatic Risk Scoring Algorithm

The system calculates the risk score using the following formula:

### Risk Score Formula

```text
Risk Score = (Severity × 2) + Leak Type Weight + Traffic Weight
```

### 1. Severity Weight

The severity value is multiplied by 2.

```text
Severity Weight = Severity × 2
```

### 2. Leakage Type Weight

| Leak Type | Weight |
|---|---:|
| Pipe Burst | +3 |
| Underground | +2 |
| Dripping | +1 |

### 3. Traffic Density Weight

| Traffic Density | Weight |
|---|---:|
| High | +2 |
| Medium | +1 |
| Low | +0 |

### 4. Risk Level Classification

| Risk Score | Risk Level |
|---|---|
| 10 or above | HIGH |
| 5–9 | MEDIUM |
| Below 5 | LOW |

### Example Risk Calculation

Consider a leakage incident with the following details:

```text
Location: Main Road
Leak Type: Pipe Burst
Severity: 4
Traffic Density: High
```

Calculation:

```text
Risk Score = (4 × 2) + 3 + 2
           = 8 + 3 + 2
           = 13
```

<badge color="danger">HIGH RISK</badge>

The system classifies this incident as HIGH RISK because its calculated score is 13.

## 🗄️ Database Design

**Database Name:** `leakalertdb`

**Table Name:** `leak_reports`

### Leak Reports Table Structure

| Column Name | Data Type | Description |
|---|---|---|
| id | INT | Unique report ID |
| location | VARCHAR | Leakage location |
| leak_type | VARCHAR | Type of leakage |
| severity | INT | Severity level (1–5) |
| reported_by | VARCHAR | Name of reporter |
| traffic_density | VARCHAR | Traffic density |
| status | VARCHAR | Leakage report status |

### SQL Database Creation

```sql
CREATE DATABASE leakalertdb;

USE leakalertdb;

CREATE TABLE leak_reports (
    id INT AUTO_INCREMENT PRIMARY KEY,
    location VARCHAR(150),
    leak_type VARCHAR(100),
    severity INT,
    reported_by VARCHAR(100),
    traffic_density VARCHAR(50),
    status VARCHAR(50) DEFAULT 'Pending'
);
```

## ⚙️ Application Menu

The application provides the following menu-driven options:

```text
     💧 LeakAlert Auto-Risk System

     ==== MENU ====

     1. Report Leakage
     2. View Reports
     3. Analyze Auto-Risk
     4. Exit

     Enter choice:
```

## 🔄 System Workflow

1. Start the Java application.
2. Load the MySQL JDBC driver.
3. Establish a connection with the LeakAlert database.
4. Display the main menu.
5. Select an operation.
6. Enter leakage information or retrieve existing reports.
7. Store leakage information in the database.
8. Calculate risk scores using severity, leakage type, and traffic density.
9. Classify each incident into Low, Medium, or High risk.
10. Display the risk analysis results.
11. Exit the application and close the database connection.

## 🚀 Installation and Execution

### Step 1: Clone the Repository

```bash
git clone https://github.com/your-username/LeakAlert.git
```

### Step 2: Create the Database

Open MySQL Workbench or MySQL Command Line and execute the database and table creation SQL commands provided above.

### Step 3: Configure Database Connection

Update the database connection details in the Java source file:

```java
static final String URL =
    "jdbc:mysql://localhost:3306/leakalertdb";

static final String USER = "root";

static final String PASS = "your_password";
```

Replace `your_password` with your MySQL password.

### Step 4: Add MySQL JDBC Driver

Download MySQL Connector/J and add the JDBC JAR file to your project's classpath.

### Step 5: Compile the Program

```bash
javac -cp ".;mysql-connector-j.jar" LeakAlertAutoRisk.java
```

### Step 6: Run the Application

```bash
java -cp ".;mysql-connector-j.jar" LeakAlertAutoRisk
```

**Note:** The above classpath commands use Windows syntax. On Linux and macOS, replace the semicolon (`;`) with a colon (`:`).

## 📁 Project Structure

```text
LeakAlert/
│
├── LeakAlertAutoRisk.java
│
├── mysql-connector-j.jar
│
├── database/
│   └── leakalertdb.sql
│
└── README.md
```

## 📚 Concepts Implemented

- Java programming fundamentals
- JDBC database connectivity
- MySQL database integration
- SQL INSERT and SELECT operations
- PreparedStatement and ResultSet
- Rule-based risk assessment
- Conditional statements
- Automatic risk score calculation
- Exception handling
- Menu-driven console application

## 🔮 Future Enhancements

- Add a feature to update leakage report status.
- Implement automatic notifications for high-risk leakage incidents.
- Add location-based leakage monitoring.
- Develop a graphical dashboard for risk visualization.
- Integrate Google Maps for identifying leakage locations.
- Add date and time tracking for leakage reports.
- Implement administrator login and authentication.
- Generate analytical reports based on leakage frequency and risk levels.
- Integrate IoT sensors for real-time water leakage detection.

## 📝 Conclusion

LeakAlert Auto-Risk System demonstrates how Java and MySQL can be integrated to develop a water leakage reporting and risk assessment application.

The system provides functionality for reporting leakage incidents, viewing stored reports, and automatically evaluating risk levels based on severity, leakage type, and traffic density.

By implementing a rule-based risk scoring algorithm, the application helps categorize incidents into Low, Medium, and High risk levels, supporting more systematic monitoring and prioritization.

Overall, this project provides a foundation for developing advanced water leakage monitoring systems with automated risk assessment and real-time monitoring capabilities.

---

## 👨‍💻 Project Information

| Category | Details |
|---|---|
| Project Name | LeakAlert Auto-Risk System |
| Domain | Water Management / Risk Assessment |
| Project Type | Java-Based Database Application |
| Programming Language | Java |
| Database | MySQL |
| Connectivity | JDBC |
| Risk Assessment | Rule-Based Algorithm |
| Main Features | Leakage Reporting and Automatic Risk Classification |

**Disclaimer:** This project uses a rule-based scoring approach for educational purposes. Its risk classifications are not validated engineering or public-safety assessments.
