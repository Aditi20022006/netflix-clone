# Netflix Clone — Full-Stack Web Application

A full-stack, Netflix-inspired movie catalog and watchlist manager.

## 🗺️ Project Architecture
```
netflix-clone/
├── backend/demo/        ← Spring Boot REST API (Port 8080)
└── netflix-frontend/    ← React Vite Frontend (Port 5173)
```

- **Backend**: Java 17 + Spring Boot 3.5 + Spring Security (JWT) + Spring Data JPA
- **Frontend**: React 19 + Vite + React Router + Axios
- **Database**: PostgreSQL (Port 5432)

---

## 🚀 Getting Started

### 📋 Prerequisites
Ensure you have the following installed on your machine:
- **Java 17** or higher
- **Maven**
- **Node.js & npm**
- **PostgreSQL**

---

### 🗄️ Database Setup
1. Start your local PostgreSQL server.
2. Create a database named `netflix_clone`:
   ```sql
   CREATE DATABASE netflix_clone;
   ```
3. Update the credentials in `backend/demo/src/main/resources/application.properties` to match your local PostgreSQL configuration:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/netflix_clone
   spring.datasource.username=<your-username>
   spring.datasource.password=<your-password>
   ```

---

### ☕ Running the Backend (Spring Boot)
1. Navigate to the backend directory:
   ```bash
   cd backend/demo
   ```
2. Build and run the application:
   ```bash
   mvn spring-boot:run
   ```
The backend server will start on `http://localhost:8080`.

---

### 🎨 Running the Frontend (React + Vite)
1. Navigate to the frontend directory:
   ```bash
   cd netflix-frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the Vite development server:
   ```bash
   npm run dev
   ```
The frontend will start on `http://localhost:5173`.

---

## 📡 REST API Endpoints

### Auth Endpoints (Public)
- `POST /register` — Register a new account (`{ name, email, password }`)
- `POST /login` — Login to receive a JWT Token (`{ email, password }`)

### Movies Endpoints (Protected)
- `GET /movies` — Get all movies
- `GET /movies/{id}` — Get movie details
- `POST /movies` — Add a new movie
- `PUT /movies/{id}` — Update movie details
- `DELETE /movies/{id}` — Delete a movie
- `GET /movies/search?title=<query>` — Search movies by title

### Watchlist Endpoints (Protected)
- `POST /watchlist` — Add movie to watchlist (`{ movieId }`)
- `GET /watchlist` — View current user's watchlist
- `DELETE /watchlist/{id}` — Remove movie from watchlist
