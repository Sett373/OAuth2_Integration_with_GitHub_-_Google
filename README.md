# OAuth2 Profile Application

A full-stack application featuring OAuth2 authentication with Google and GitHub, built with Spring Boot and React.

## 📋 Prerequisites

- **Java 17+** - [Download](https://adoptium.net/)
- **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- **Node.js 18+** - [Download](https://nodejs.org/)
- **VSCode** with Java Extension Pack
- **Git** - [Download](https://git-scm.com/)

## 🏗️ Project Structure

```
oauth2-profile-app/
├── backend/                           # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/googleOAuthGithubLogin/
│   │   │   │   ├── Model/            # User, AuthProvider, Provider
│   │   │   │   ├── Repository/       # JPA Repositories
│   │   │   │   ├── Service/          # Business Logic
│   │   │   │   ├── Controller/       # REST API Endpoints
│   │   │   │   ├── DTO/              # Data Transfer Objects
│   │   │   │   ├── Config/           # Security Configuration
│   │   │   │   └── GoogleOAuthGithubLoginApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── application-secrets.properties (gitignored)
│   │   └── test/
│   ├── pom.xml
│   └── .gitignore
│
├── frontend/                          # React Frontend
│   ├── src/
│   │   ├── pages/                    # Home, Profile
│   │   ├── services/                 # API calls
│   │   ├── App.js
│   │   └── index.js
│   ├── package.json
│   └── .gitignore
│
├── .gitignore
└── README.md


## 📡 API Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/user` | Check authentication status | No |
| GET | `/api/profile` | Get user profile | Yes |
| PUT | `/api/profile` | Update profile | Yes |
| POST | `/logout` | Logout user | Yes |
| GET | `/oauth2/authorization/google` | Login with Google | No |
| GET | `/oauth2/authorization/github` | Login with GitHub | No |

## 🔒 Security Features

- ✅ OAuth2 authentication with Google and GitHub
- ✅ Session-based authentication
- ✅ CSRF protection
- ✅ CORS configuration for React frontend
- ✅ Secure secret management
- ✅ Input validation on profile updates


## 🛠️ Tech Stack

**Backend:**
- Spring Boot 3.x
- Spring Security
- Spring Data JPA
- OAuth2 Client
- H2 Database (dev) / MySQL/PostgreSQL (prod)
- Lombok

**Frontend:**
- React 18
- React Router DOM
- Axios
- CSS3

## 📝 Environment Variables

### Backend (`application-secrets.properties`)

```properties
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret
GITHUB_CLIENT_ID=your-github-client-id
GITHUB_CLIENT_SECRET=your-github-client-secret
```

## 🐛 Troubleshooting

### Backend Issues

**Port 8080 already in use:**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Mac/Linux
lsof -ti:8080 | xargs kill -9
```

**Database connection error:**
- Check `application.properties` has correct database URL
- Verify H2 console at `http://localhost:8080/h2-console`

**OAuth2 redirect error:**
- Verify redirect URIs in Google/GitHub console match exactly
- Must be: `http://localhost:8080/login/oauth2/code/{provider}`

### Frontend Issues

**CORS error:**
- Verify backend `SecurityConfig.java` has correct CORS configuration
- Check `http://localhost:3000` is in allowed origins

**API calls failing:**
- Ensure backend is running on port 8080
- Check `axios.defaults.withCredentials = true` in `api.js`

**Not redirecting after login:**
- Verify `successHandler` in `SecurityConfig.java` redirects to `http://localhost:3000/profile`

## 📦 Building for Production

### Backend

```bash
cd backend
mvn clean package
java -jar target/googleOAuthGithubLogin-0.0.1-SNAPSHOT.jar
```

### Frontend

```bash
cd frontend
npm run build
# Deploy the 'build' folder to your hosting service
```

This project is licensed under the MIT License.

## 👤 Author

Leo Jake Delos Cientos
- GitHub: [@Sett373](https://github.com/Sett373)

## 🔑 Environment Variables

This project uses secrets stored in `application-secrets.properties` (excluded via `.gitignore`).