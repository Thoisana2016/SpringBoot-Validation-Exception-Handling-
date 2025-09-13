# Student Service API

A simple Spring Boot application for managing student data with validation and global exception handling.

## Features

- Create student using `POST /students`
- Get all students using `GET /students`
- Validates fields:
  - check studentDto for fields
- Uses `@Valid` for request validation
- Handles exceptions globally using `@RestControllerAdvice`
