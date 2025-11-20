# Issue Tracker Application

This is a simple Issue Tracker application consisting of a Spring Boot backend and a React frontend.

## Technologies Used

### Backend
*   **Java 17**
*   **Spring Boot 3.x**
*   **Spring Data JPA**
*   **MySQL** (or H2 in-memory for development/testing if configured)
*   **MapStruct** for DTO mapping
*   **Gradle** as build tool
*   **Testcontainers** for integration tests

### Frontend
*   **React 18+**
*   **TypeScript**
*   **Vite** as build tool
*   **Tailwind CSS** with **DaisyUI** for styling

## How to Run

### 1. Prerequisites

*   **Java Development Kit (JDK) 17 or higher**
*   **Node.js (LTS version) and npm/yarn/bun** (for frontend)
*   **MySQL Database** (if running without in-memory option, ensure it's running and accessible)

### 2. Backend Setup and Run

1.  **Navigate to the project root directory:**
    ```bash
    cd /path/to/your/project
    ```
2.  **Ensure MySQL is running:**
    *   If you have a local MySQL instance, ensure it's started.
    *   Update `src/main/resources/application.properties` with your MySQL database credentials if they differ from the defaults (user=user, password=user, db=mydatabase).
3.  **Run the Spring Boot application:**
    ```bash
    ./gradlew bootRun
    ```
    The backend will start on `http://localhost:8080`.

### 3. Frontend Setup and Run

1.  **Navigate to the frontend directory:**
    ```bash
    cd frontend
    ```
2.  **Install dependencies:**
    ```bash
    npm install  # or yarn install or bun install
    ```
3.  **Start the development server:**
    ```bash
    npm run dev  # or yarn dev or bun dev
    ```
    The frontend will typically start on `http://localhost:5173`.

Once both the backend and frontend are running, open your browser to the frontend URL (e.g., `http://localhost:5173`) to access the application.

## API Endpoints

All API endpoints are prefixed with `/api`. The base URL for the backend is `http://localhost:8080`.

### 1. Create a New Issue

*   **Endpoint:** `POST /api/issues`
*   **Description:** Creates a new issue with a given title, description, and initial status.
*   **Request Body (`application/json`):**
    ```json
    {
        "title": "Bug Report: Login button unresponsive",
        "description": "The login button does not react to clicks on the user profile page.",
        "status": "TODO"
    }
    ```
    *   `title` (string, required): The title of the issue.
    *   `description` (string, required): A detailed description of the issue.
    *   `status` (string, required): The initial status of the issue (e.g., "TODO", "IN_PROGRESS", "DONE").
*   **Response (201 Created) (`application/json`):**
    ```json
    {
        "id": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
        "title": "Bug Report: Login button unresponsive",
        "description": "The login button does not react to clicks on the user profile page.",
        "status": "TODO"
    }
    ```

### 2. Get All Issues

*   **Endpoint:** `GET /api/issues`
*   **Description:** Retrieves a list of all issues. Can be filtered by status.
*   **Query Parameters:**
    *   `status` (optional, string): Filter issues by a specific status (e.g., `?status=TODO`).
*   **Example Request:**
    *   `GET http://localhost:8080/api/issues`
    *   `GET http://localhost:8080/api/issues?status=IN_PROGRESS`
*   **Response (200 OK) (`application/json`):**
    ```json
    [
        {
            "id": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
            "title": "Bug Report: Login button unresponsive",
            "description": "The login button does not react to clicks on the user profile page.",
            "status": "TODO"
        },
        {
            "id": "b2c3d4e5-f6a7-8901-2345-67890abcdef1",
            "title": "Feature: Implement dark mode",
            "description": "Add a toggle to switch between light and dark themes.",
            "status": "IN_PROGRESS"
        }
    ]
    ```

### 3. Get All Available Issue Statuses

*   **Endpoint:** `GET /api/issues/statuses`
*   **Description:** Retrieves a list of all possible issue statuses (e.g., for dropdowns).
*   **Response (200 OK) (`application/json`):**
    ```json
    [
        {
            "name": "TODO"
        },
        {
            "name": "IN_PROGRESS"
        },
        {
            "name": "DONE"
        }
    ]
    ```

### 4. Change Issue Status

*   **Endpoint:** `PUT /api/issues/{id}/status`
*   **Description:** Updates the status of an existing issue identified by its ID.
*   **Path Parameters:**
    *   `id` (string, required): The UUID of the issue to update.
*   **Request Body (`application/json`):**
    ```json
    {
        "newStatus": "DONE"
    }
    ```
    *   `newStatus` (string, required): The new status for the issue.
*   **Example Request:**
    *   `PUT http://localhost:8080/api/issues/a1b2c3d4-e5f6-7890-1234-567890abcdef/status`
*   **Response (200 OK) (`application/json`):**
    ```json
    {
        "id": "a1b2c3d4-e5f6-7890-1234-567890abcdef",
        "title": "Bug Report: Login button unresponsive",
        "description": "The login button does not react to clicks on the user profile page.",
        "status": "DONE"
    }
    ```

## Error Handling

The application uses `@RestControllerAdvice` to handle exceptions globally. Common responses for errors include:

*   **400 Bad Request:** For invalid request bodies (e.g., validation errors) or malformed status names.
*   **404 Not Found:** For resources that do not exist (e.g., trying to change the status of a non-existent issue).
