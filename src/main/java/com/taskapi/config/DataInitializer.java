package com.taskapi.config;

import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(TaskRepository taskRepository) {
        return args -> {
            // Sample Task 1
            Task task1 = new Task();
            task1.setTitle("Complete Spring Boot Tutorial");
            task1.setDescription("Learn Spring Boot fundamentals and build REST APIs");
            task1.setStatus(Task.TaskStatus.IN_PROGRESS);
            task1.setPriority(Task.Priority.HIGH);
            task1.setDueDate(LocalDateTime.now().plusDays(7));
            
            // Sample Task 2
            Task task2 = new Task();
            task2.setTitle("Review Pull Requests");
            task2.setDescription("Review and merge pending pull requests on GitHub");
            task2.setStatus(Task.TaskStatus.PENDING);
            task2.setPriority(Task.Priority.MEDIUM);
            task2.setDueDate(LocalDateTime.now().plusDays(2));
            
            // Sample Task 3
            Task task3 = new Task();
            task3.setTitle("Update Project Documentation");
            task3.setDescription("Update README and API documentation");
            task3.setStatus(Task.TaskStatus.PENDING);
            task3.setPriority(Task.Priority.LOW);
            task3.setDueDate(LocalDateTime.now().plusDays(14));
            
            // Sample Task 4
            Task task4 = new Task();
            task4.setTitle("Fix Production Bug");
            task4.setDescription("Critical bug in authentication module needs immediate fix");
            task4.setStatus(Task.TaskStatus.IN_PROGRESS);
            task4.setPriority(Task.Priority.URGENT);
            task4.setDueDate(LocalDateTime.now().plusHours(4));
            
            // Sample Task 5
            Task task5 = new Task();
            task5.setTitle("Database Migration");
            task5.setDescription("Migrate from H2 to PostgreSQL");
            task5.setStatus(Task.TaskStatus.COMPLETED);
            task5.setPriority(Task.Priority.HIGH);
            task5.setDueDate(LocalDateTime.now().minusDays(1));
            
            taskRepository.save(task1);
            taskRepository.save(task2);
            taskRepository.save(task3);
            taskRepository.save(task4);
            taskRepository.save(task5);
            
            System.out.println("✅ Sample data initialized successfully!");
        };
    }
}
