package com.eduhub.controller;

import com.eduhub.model.Enrollment;
import com.eduhub.model.User;
import com.eduhub.repository.EnrollmentRepository;
import com.eduhub.repository.UserRepository;
import com.eduhub.security.services.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<Enrollment>> getUserEnrollments(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<Enrollment> enrollments = enrollmentRepository.findByStudentId(userDetails.getId());
        return ResponseEntity.ok(enrollments);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id, Authentication authentication) {
        Optional<Enrollment> enrollment = enrollmentRepository.findById(id);
        if (enrollment.isPresent()) {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            if (enrollment.get().getStudent().getId().equals(userDetails.getId())) {
                return ResponseEntity.ok(enrollment.get());
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Enrollment> enrollInCourse(@RequestBody Enrollment enrollment, Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        Optional<User> student = userRepository.findById(userDetails.getId());

        if (student.isPresent()) {
            enrollment.setStudent(student.get());
            Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
            return ResponseEntity.ok(savedEnrollment);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/progress")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Enrollment> updateProgress(@PathVariable Long id, @RequestBody Double progress, Authentication authentication) {
        Optional<Enrollment> enrollmentOptional = enrollmentRepository.findById(id);
        if (enrollmentOptional.isPresent()) {
            Enrollment enrollment = enrollmentOptional.get();
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            if (enrollment.getStudent().getId().equals(userDetails.getId())) {
                enrollment.setProgress(progress);
                Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);
                return ResponseEntity.ok(updatedEnrollment);
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByCourse(@PathVariable Long courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
        return ResponseEntity.ok(enrollments);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT') or hasRole('ADMIN')")
    public ResponseEntity<Void> unenrollFromCourse(@PathVariable Long id, Authentication authentication) {
        Optional<Enrollment> enrollmentOptional = enrollmentRepository.findById(id);
        if (enrollmentOptional.isPresent()) {
            Enrollment enrollment = enrollmentOptional.get();
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

            if (enrollment.getStudent().getId().equals(userDetails.getId()) || userDetails.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                enrollmentRepository.delete(enrollment);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}