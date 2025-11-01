package com.eduhub.config;

import com.eduhub.model.*;
import com.eduhub.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create roles
        Role studentRole = roleRepository.findByName(ERole.ROLE_STUDENT)
                .orElseGet(() -> {
                    Role role = new Role(ERole.ROLE_STUDENT);
                    return roleRepository.save(role);
                });

        Role instructorRole = roleRepository.findByName(ERole.ROLE_INSTRUCTOR)
                .orElseGet(() -> {
                    Role role = new Role(ERole.ROLE_INSTRUCTOR);
                    return roleRepository.save(role);
                });

        Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                .orElseGet(() -> {
                    Role role = new Role(ERole.ROLE_ADMIN);
                    return roleRepository.save(role);
                });

        // Create sample users
        User instructor1 = new User();
        instructor1.setUsername("instructor1");
        instructor1.setPassword(passwordEncoder.encode("password123"));
        instructor1.setEmail("instructor1@example.com");
        instructor1.setEnabled(true);
        instructor1.setFirstName("John");
        instructor1.setLastName("Doe");
        instructor1.setRoles(new HashSet<>(Arrays.asList(instructorRole)));

        User student1 = new User();
        student1.setUsername("student1");
        student1.setPassword(passwordEncoder.encode("password123"));
        student1.setEmail("student1@example.com");
        student1.setEnabled(true);
        student1.setFirstName("Jane");
        student1.setLastName("Smith");
        student1.setRoles(new HashSet<>(Arrays.asList(studentRole)));

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@example.com");
        admin.setEnabled(true);
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setRoles(new HashSet<>(Arrays.asList(adminRole)));

        userRepository.saveAll(Arrays.asList(instructor1, student1, admin));

        // Create sample courses
        Course course1 = new Course();
        course1.setTitle("Introduction to Java Programming");
        course1.setDescription("Learn the basics of Java programming language");
        course1.setInstructor(instructor1);
        course1.setCategory("Programming");
        course1.setPrice(99.99);
        course1.setDuration(40);

        Course course2 = new Course();
        course2.setTitle("Spring Boot for Beginners");
        course2.setDescription("Build web applications with Spring Boot");
        course2.setInstructor(instructor1);
        course2.setCategory("Web Development");
        course2.setPrice(149.99);
        course2.setDuration(60);

        courseRepository.saveAll(Arrays.asList(course1, course2));

        // Create sample lessons
        Lesson lesson1 = new Lesson();
        lesson1.setTitle("What is Java?");
        lesson1.setContent("Java is a high-level, class-based, object-oriented programming language.");
        lesson1.setVideoUrl("https://example.com/video1");
        lesson1.setOrderInCourse(1);
        lesson1.setCourse(course1);

        Lesson lesson2 = new Lesson();
        lesson2.setTitle("Setting up Java Environment");
        lesson2.setContent("Install JDK and set up your development environment.");
        lesson2.setVideoUrl("https://example.com/video2");
        lesson2.setOrderInCourse(2);
        lesson2.setCourse(course1);

        lessonRepository.saveAll(Arrays.asList(lesson1, lesson2));

        // Create sample enrollment
        Enrollment enrollment1 = new Enrollment();
        enrollment1.setStudent(student1);
        enrollment1.setCourse(course1);
        enrollment1.setProgress(25.0);

        enrollmentRepository.save(enrollment1);

        // Create sample quiz
        Quiz quiz1 = new Quiz();
        quiz1.setTitle("Java Basics Quiz");
        quiz1.setCourse(course1);

        quizRepository.save(quiz1);

        // Create sample questions
        Question question1 = new Question();
        question1.setText("What is the main method signature in Java?");
        question1.setOptions(Arrays.asList(
            "public static void main(String[] args)",
            "public void main(String args)",
            "static public void main(String[] args)",
            "public static main(String[] args)"
        ));
        question1.setCorrectAnswer(0);
        question1.setQuiz(quiz1);

        questionRepository.save(question1);
    }
}