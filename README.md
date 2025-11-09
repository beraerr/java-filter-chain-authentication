# Lab 5: Filters and HTTP Basic Authentication

This project implements a simple HTTP server with two filters using the Chain of Responsibility design pattern. The filters handle request logging and HTTP Basic Authentication.

## What This Project Does

This is a basic HTTP server that demonstrates:
- Chain of Responsibility Pattern: How filters can be chained together to process requests
- Logging Filter: Logs request information (time, method, path) and response status
- Authentication Filter: Implements HTTP Basic Authentication to protect endpoints

## Assignment Requirements

The assignment required implementing two filters:

### 1. Logging Filter
- Logs the time of each request
- Logs the HTTP method and request path
- Logs the response status code and message after processing

### 2. Authentication Filter
- Reads the Authorization header from requests
- Decodes and validates credentials using HTTP Basic Authentication
- Returns 401 Unauthorized with WWW-Authenticate header if credentials are missing or invalid
- Allows valid requests to proceed through the filter chain

## How to Run

### Prerequisites
- Java (JDK 17 or higher)
- Gradle

### Running the Server

1. Build the project:
```bash
./gradlew build
```

2. Run the server:
```bash
./gradlew run
```

Or run directly from IDE by executing Main.java.

The server will start on port 8080. You should see:
```
Server started on port 8080
```

## Testing

### Test Credentials
- Username: admin
- Password: password

### Test Scenarios

#### 1. Request without Authorization header (should return 401)
```bash
curl -v http://localhost:8080/test
```

Expected response:
- HTTP Status: 401 Unauthorized
- Header: WWW-Authenticate: Basic realm="Restricted"
- Body: 401 Unauthorized

#### 2. Request with invalid credentials (should return 401)
```bash
curl -v -u wronguser:wrongpass http://localhost:8080/test
```

Expected response:
- HTTP Status: 401 Unauthorized
- Header: WWW-Authenticate: Basic realm="Restricted"
- Body: 401 Unauthorized

#### 3. Request with valid credentials (should return 200)
```bash
curl -v -u admin:password http://localhost:8080/test
```

Expected response:
- HTTP Status: 200 OK
- Body: OK

### Checking Logs

When you make requests, you should see logs in the console showing:
- Request time
- HTTP method and path
- Response status code and message

Example log output:
```
Request Time: 2024-01-15 14:30:25
HTTP Method: GET, Path: /test
Response Status: 200 OK
```

## How It Works

### Chain of Responsibility Pattern

The filters are executed in sequence:
1. LoggingFilter runs first:
   - Logs request time, method, and path
   - Calls chain.doFilter() to continue
   - After the chain completes, logs response status

2. AuthenticationFilter runs second:
   - Checks for Authorization header
   - Decodes Base64 credentials
   - Validates username/password
   - If valid: sets authentication in SecurityContext and continues
   - If invalid: returns 401 and stops the chain

3. If both filters pass, the request reaches the controller

### HTTP Basic Authentication

The Authorization header format:
```
Authorization: Basic base64(username:password)
```

For example, admin:password becomes:
```
Authorization: Basic YWRtaW46cGFzc3dvcmQ=
```

The filter:
1. Extracts the "Basic " prefix
2. Decodes the Base64 string
3. Splits into username and password
4. Validates against stored credentials

## Key Classes

- LoggingFilter: Logs request time, method, path, and response status
- AuthenticationFilter: Validates HTTP Basic Authentication credentials
- FilterChain: Manages filter execution order
- FrontController: Executes filter chain and routes requests
- SecurityContext: Thread-local storage for authentication data

## Notes

- The server runs on port 8080 by default
- Valid credentials are hardcoded as admin:password in AuthenticationFilter
- The /test endpoint is available for testing
- All requests go through the filter chain before reaching controllers

