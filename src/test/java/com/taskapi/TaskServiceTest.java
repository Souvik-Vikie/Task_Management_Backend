package com.taskapi;

import com.taskapi.dto.TaskDTO;
import com.taskapi.model.Task;
import com.taskapi.repository.TaskRepository;
import com.taskapi.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TaskServiceTest {
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private TaskRepository taskRepository;
    
    private TaskDTO testTaskDTO;
    
    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();
        
        testTaskDTO = new TaskDTO();
        testTaskDTO.setTitle("Test Task");
        testTaskDTO.setDescription("Test Description");
        testTaskDTO.setStatus(Task.TaskStatus.PENDING);
        testTaskDTO.setPriority(Task.Priority.MEDIUM);
    }
    
    @Test
    void testCreateTask() {
        TaskDTO createdTask = taskService.createTask(testTaskDTO);
        
        assertNotNull(createdTask.getId());
        assertEquals("Test Task", createdTask.getTitle());
        assertEquals(Task.TaskStatus.PENDING, createdTask.getStatus());
    }
    
    @Test
    void testGetAllTasks() {
        taskService.createTask(testTaskDTO);
        
        var tasks = taskService.getAllTasks();
        
        assertFalse(tasks.isEmpty());
        assertTrue(tasks.size() >= 1);
    }
    
    @Test
    void testGetTaskById() {
        TaskDTO createdTask = taskService.createTask(testTaskDTO);
        
        TaskDTO foundTask = taskService.getTaskById(createdTask.getId());
        
        assertNotNull(foundTask);
        assertEquals(createdTask.getId(), foundTask.getId());
        assertEquals("Test Task", foundTask.getTitle());
    }
    
    @Test
    void testUpdateTask() {
        TaskDTO createdTask = taskService.createTask(testTaskDTO);
        
        createdTask.setTitle("Updated Task");
        createdTask.setStatus(Task.TaskStatus.COMPLETED);
        
        TaskDTO updatedTask = taskService.updateTask(createdTask.getId(), createdTask);
        
        assertEquals("Updated Task", updatedTask.getTitle());
        assertEquals(Task.TaskStatus.COMPLETED, updatedTask.getStatus());
    }
    
    @Test
    void testDeleteTask() {
        TaskDTO createdTask = taskService.createTask(testTaskDTO);
        Long taskId = createdTask.getId();
        
        taskService.deleteTask(taskId);
        
        assertThrows(Exception.class, () -> taskService.getTaskById(taskId));
    }
    
    @Test
    void testGetTasksByStatus() {
        testTaskDTO.setStatus(Task.TaskStatus.IN_PROGRESS);
        taskService.createTask(testTaskDTO);
        
        var tasks = taskService.getTasksByStatus(Task.TaskStatus.IN_PROGRESS);
        
        assertFalse(tasks.isEmpty());
        assertTrue(tasks.stream().allMatch(t -> t.getStatus() == Task.TaskStatus.IN_PROGRESS));
    }
    
    @Test
    void testSearchTasksByTitle() {
        taskService.createTask(testTaskDTO);
        
        var tasks = taskService.searchTasksByTitle("Test");
        
        assertFalse(tasks.isEmpty());
        assertTrue(tasks.stream().anyMatch(t -> t.getTitle().contains("Test")));
    }
}
