# Task 1: Smart Text Analyzer

This project is a solution for the "Smart Text Analyzer" task as part of the Eagle Point AI technical assessment. It is a Spring Boot application that provides a REST API to analyze a given text and return a comprehensive analysis.

## Technology Stack

- **Java:** Version 21
- **Spring Boot:** Version 3.2.0
- **Maven:** For dependency management and build automation

## API Endpoint

The application exposes a single endpoint to perform text analysis.

- **URL:** `/api/v1/analyze`
- **HTTP Method:** `POST`
- **Content-Type:** `application/json`

### Request Body

The API expects a JSON object with a single key, `text`, containing the string to be analyzed.

**Example:**
```json
{
    "text": "A curious cat explores the garden while the birds sing and the sun rises"
}
```

### Success Response

Upon successful analysis, the API returns a JSON object containing the following fields:

- `wordCount`: Total number of words.
- `averageWordLength`: The average length of a word, rounded to two decimal places.
- `longestWords`: A list of the longest word(s) found in the text.
- `wordFrequency`: A map showing the frequency of each word (case-insensitive).

**Example:**
```json
{
  "wordCount": 14,
  "averageWordLength": 4.21,
  "longestWords": [
    "explores"
  ],
  "wordFrequency": {
    "the": 3,
    "a": 1,
    "curious": 1,
    "and": 1,
    "explores": 1,
    "cat": 1,
    "sing": 1,
    "garden": 1,
    "birds": 1,
    "while": 1,
    "rises": 1,
    "sun": 1
  }
}
```

## How to Run the Application

### Prerequisites

- Java Development Kit (JDK) 21 
- Apache Maven

### Steps

1.  **Clone the Repository:**
    ```bash and it is publick repo
    git clone https://github.com/salhe123/Text-Analyzer
    cd text-analyzer
    ```

2.  **Build the Project:**
    Use the Maven wrapper to build the project. This will download dependencies and compile the source code.
    ```bash
    ./mvnw clean install
    ```

3.  **Run the Application:**
    You can run the application using the Spring Boot Maven plugin:
    ```bash
    ./mvnw spring-boot:run
    ```
    Alternatively, you can run the compiled JAR file directly:
    ```bash
    java -jar target/text-analyzer-0.0.1.jar
    ```

The application will start and be available on `http://localhost:8080`.

## How to Test the Endpoint

You can use a tool like `curl` or Postman to test the API.

### Using `curl`

Open a terminal and run the following command:

```bash
curl -X POST http://localhost:8080/api/v1/analyze \
-H "Content-Type: application/json" \
-d '{"text": "A curious cat explores the garden while the birds sing and the sun rises"}'
```

You should see the JSON analysis printed to your console.

