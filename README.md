# DecisionLens AI

DecisionLens AI is a business analytics platform that allows users to upload
CSV datasets, validate and store the data, calculate key performance
indicators (KPIs), detect unusual values, and view generated insights through
an interactive dashboard.

The system is designed to simplify the process of turning raw CSV data into
useful business-oriented information without requiring users to manually
calculate metrics or inspect every value.

## Features

- CSV dataset upload
- CSV structure and validation checks
- Dataset storage using MySQL
- Dataset listing and management
- Dataset deletion
- Automatic KPI calculation
- Row and column statistics
- Minimum, maximum, average and total calculations
- Numeric anomaly detection
- Multiple anomaly identification
- Generated dataset insights
- Interactive dataset dashboard
- REST API backend
- React-based frontend
- Loading, empty and error states
- Responsive dashboard interface

## Who Can Use DecisionLens AI?

DecisionLens AI can be useful for people who work with structured business
or operational datasets and want quick analytical summaries.

Potential users include:

- Small business owners
- Business analysts
- Students learning data analytics
- Researchers working with structured datasets
- Sales and operations teams
- Managers who need quick KPI summaries
- Developers testing data-analysis workflows

The current version is especially suitable for CSV-based datasets containing
a text identifier column followed by numeric columns.

## Example Use Cases

### Sales Analysis
Upload sales data and quickly view:

- Total values
- Average values
- Minimum and maximum values
- Quantity statistics
- Unusually high numeric values

### Business Data Inspection
Use the dashboard to quickly identify potentially unusual values before
performing deeper analysis.

### Academic / Project Demonstration
The platform can also be used as an educational project to demonstrate:

- Full-stack development
- REST APIs
- Database integration
- CSV processing
- Data validation
- KPI computation
- Anomaly detection
- React dashboard development

## System Architecture

The application follows a frontend-backend architecture:

```text
React + Vite Frontend
        |
        v
     REST API
        |
        v
Spring Boot Backend
        |
        v
   Service Layer
        |
        v
 Repository Layer
        |
        v
      MySQL
```

### Dataset Processing Pipeline

```text
CSV Upload
    |
    v
Validation
    |
    v
Dataset Storage
    |
    v
Row Storage
    |
    v
Column Mapping
    |
    v
KPI Calculation
    |
    v
Anomaly Detection
    |
    v
Insight Generation
    |
    v
Interactive Dashboard
```

## Technology Stack

### Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- OpenCSV
- Maven
- Lombok

### Frontend

- React
- Vite
- JavaScript
- Tailwind CSS
- React Router
- lucide-react

## Project Structure

```text
decisionlens-ai/
│
├── Backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── docs/
│   │   ├── API_DESIGN.md
│   │   └── ARCHITECTURE.md
│   ├── pom.xml
│   ├── README.md
│   └── .gitignore
│
├── Frontend/
│   ├── src/
│   ├── package.json
│   ├── README.md
│   └── .gitignore
│
├── screenshots/
│   ├── 01-overview.png
│   ├── 02-upload-process.png
│   ├── 03-upload-success.png
│   ├── 04-dashboard-kpis.png
│   ├── 05_single-anomaly.png
│   ├── 06_multiple_anomaly.png
│   ├── 07_AI_insights.png
│   ├── 08_invalid_csv.png
│   └── 09_deleted_confirmation.png
│
└── README.md
```

## API Overview

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/datasets/upload` | Upload and validate a CSV |
| GET | `/api/datasets` | List all datasets |
| GET | `/api/datasets/{id}` | Retrieve a dataset |
| DELETE | `/api/datasets/{id}` | Delete a dataset |
| GET | `/api/dashboard/{id}` | Retrieve dashboard information |
| GET | `/api/kpis/{id}` | Retrieve KPIs |
| GET | `/api/anomalies/{id}` | Retrieve detected anomalies |
| GET | `/api/insights/{id}` | Retrieve generated insights |
| POST | `/api/insights/generate/{id}` | Generate insights for a dataset |

Detailed API documentation is available in:

`Backend/docs/API_DESIGN.md`

Detailed architecture documentation is available in:

`Backend/docs/ARCHITECTURE.md`

## Screenshots

### 1. Overview

![Overview](screenshots/01-overview.png)

### 2. Dataset Upload

![Dataset Upload](screenshots/02-upload-process.png)

### 3. Upload Success

![Upload Success](screenshots/03-upload-success.png)

### 4. Dataset Dashboard and KPIs

![Dashboard KPIs](screenshots/04-dashboard-kpis.png)

### 5. Single Anomaly Detection

![Single Anomaly](screenshots/05_single-anomaly.png)

### 6. Multiple Anomaly Detection

![Multiple Anomalies](screenshots/06_multiple_anomaly.png)

### 7. Generated Insights

![AI Insights](screenshots/07_AI_insights.png)

### 8. Invalid CSV Validation

![Invalid CSV](screenshots/08_invalid_csv.png)

### 9. Dataset Deletion

![Dataset Deletion](screenshots/09_deleted_confirmation.png)

## How to Run

### Prerequisites

Make sure the following are installed:

- Java 21
- MySQL
- Maven or the included Maven Wrapper
- Node.js and npm

### 1. Create the MySQL Database

Open MySQL and run:

```sql
CREATE DATABASE decisionlens_ai;
```

### 2. Configure the Backend

Navigate to:

```text
Backend/src/main/resources/
```

Copy:

```text
application.properties.example
```

and create:

```text
application.properties
```

Set your database password through the `DB_PASSWORD` environment variable.

The real `application.properties` file is intentionally ignored by Git.

### 3. Start the Backend

From the `Backend` directory:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The backend runs on:

```text
http://localhost:8081
```

### 4. Start the Frontend

Open another terminal and navigate to:

```text
Frontend/
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend runs on:

```text
http://localhost:5173
```

The frontend communicates with the backend through:

```text
http://localhost:8081/api
```

## Example CSV

The current implementation expects the first column to be text and the
remaining columns to contain numeric values.

Example:

```csv
product,price,quantity
Laptop,999.99,5
Mouse,25.50,50
Keyboard,45.00,30
Monitor,199.99,15
```

## Data Validation

The application validates uploaded CSV files before storing them.

For example, malformed CSV data can be rejected when the number of values
in a row does not match the expected number of columns.

This prevents invalid data from being processed as a valid dataset.

## Anomaly Detection

The current implementation identifies unusually high numeric values based
on the application's configured anomaly-detection logic.

The dashboard displays detected anomalies separately so that users can
quickly identify potentially unusual values.

## Dataset Management

Users can:

- View uploaded datasets
- Open a dataset dashboard
- Analyze dataset KPIs
- View detected anomalies
- Generate insights
- Delete datasets

Dataset deletion also removes the associated records maintained by the
backend.

## Insights

The current implementation generates plain-language insights from the
computed dataset information.

These insights are currently **template-generated from calculated data**.
The project does not currently use an external LLM API.

Future versions could integrate an LLM for natural-language questions,
deeper explanations, and conversational analysis.

## Current Limitations

The current version primarily supports:

- CSV files
- Structured tabular datasets
- Numeric analysis after the first text column
- Local MySQL storage
- Local development environments

## Future Improvements

Possible future improvements include:

- LLM-powered natural-language data analysis
- Conversational querying of datasets
- More advanced statistical anomaly detection
- Excel file support
- Data visualization and charts
- User authentication
- Role-based access control
- Cloud deployment
- Larger dataset optimization
- Advanced filtering and reporting

## Project Status

The current version provides a complete working flow:

```text
Upload CSV
    ↓
Validate Data
    ↓
Store Dataset
    ↓
Calculate KPIs
    ↓
Detect Anomalies
    ↓
Generate Insights
    ↓
View Dashboard
    ↓
Manage / Delete Dataset
```

The project is currently functional as a local full-stack business analytics
application.