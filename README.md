# EduHub - Educational Platform

EduHub is a comprehensive educational platform built with Spring Boot that provides course management, enrollment tracking, quizzes, and progress monitoring for students and instructors.

## Features

- **User Management**: Role-based authentication with JWT tokens (Student, Instructor, Admin)
- **Course Management**: Create and manage courses with lessons and content
- **Enrollment System**: Students can enroll in courses and track progress
- **Quiz System**: Create quizzes with multiple-choice questions
- **Progress Tracking**: Monitor lesson completion and overall course progress
- **RESTful APIs**: Complete API endpoints for all functionality

## Technology Stack

- **Backend**: Spring Boot 3.4.0
- **Database**: H2 (in-memory for development)
- **Security**: JWT Authentication with Spring Security
- **ORM**: Spring Data JPA with Hibernate
- **Validation**: Bean Validation
- **Build Tool**: Maven

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd eduhub
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8081`

### Database Access

H2 Console is available at: `http://localhost:8081/h2-console`

- JDBC URL: `jdbc:h2:mem:eduhubdb`
- Username: `sa`
- Password: `password`

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Courses
- `GET /api/courses` - Get all courses
- `GET /api/courses/{id}` - Get course by ID
- `POST /api/courses` - Create new course (Instructor/Admin)
- `PUT /api/courses/{id}` - Update course (Instructor/Admin)
- `DELETE /api/courses/{id}` - Delete course (Instructor/Admin)

### Enrollments
- `GET /api/enrollments` - Get user enrollments
- `POST /api/enrollments` - Enroll in course
- `PUT /api/enrollments/{id}/progress` - Update progress

### Quizzes
- `GET /api/quizzes/course/{courseId}` - Get quizzes for course
- `POST /api/quizzes` - Create quiz (Instructor)
- `GET /api/quizzes/{id}/questions` - Get quiz questions

## Sample Data

The application loads sample data on startup including:
- Users: instructor1, student1, admin (password: password123/admin123)
- Courses: Java Programming, Spring Boot
- Lessons and quizzes with sample content

## Security

- JWT tokens are required for authenticated endpoints
- Role-based access control (STUDENT, INSTRUCTOR, ADMIN)
- Password encryption using BCrypt

## Development

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package
java -jar target/eduhub-0.0.1-SNAPSHOT.jar
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.