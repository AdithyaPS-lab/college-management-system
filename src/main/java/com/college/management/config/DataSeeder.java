package com.college.management.config;

import com.college.management.model.Course;
import com.college.management.model.Role;
import com.college.management.model.User;
import com.college.management.repository.CourseRepository;
import com.college.management.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedDatabase(
            UserRepository userRepository,
            CourseRepository courseRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User(
                        "admin",
                        passwordEncoder.encode("admin123"),
                        "System Administrator",
                        Role.ADMIN
                ));
                userRepository.save(new User(
                        "faculty",
                        passwordEncoder.encode("faculty123"),
                        "Dr. Alan Turing",
                        Role.FACULTY
                ));
                userRepository.save(new User(
                        "student",
                        passwordEncoder.encode("student123"),
                        "Grace Hopper",
                        Role.STUDENT
                ));
            }

            if (courseRepository.count() == 0) {
                courseRepository.save(new Course("CS101", "Introduction to Java Programming", "Computer Science"));
                courseRepository.save(new Course("CS202", "Data Structures and Algorithms", "Computer Science"));
                courseRepository.save(new Course("EC301", "Digital Logic Design", "Electronics"));
            }
        };
    }
}