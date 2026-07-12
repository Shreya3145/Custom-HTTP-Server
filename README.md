# Custom HTTP Server

A lightweight HTTP server built from scratch using Java sockets and multithreading. Designed to understand low-level networking, request handling, and concurrent processing.

## Tech Stack
- Java
- Java Sockets
- Multithreading (ExecutorService)
- Jackson (JSON processing)

## Features
- Multi-threaded request handling using a thread pool
- HTTP request parsing (headers, method, body)
- Response construction with appropriate status codes
- Middleware chain for request processing (logging with timestamps, routing)
- JSON serialization and deserialization using Jackson
- Basic routing mechanism for handling endpoints
- Adding keep-alive mechanism
- Including a query-params parsing logic for params in path

## Usage

```bash
# Make a request
curl "http://localhost:8080/users?id=123"
```
