package com.todo.rails.elite.starter.code.error;

import com.todo.rails.elite.starter.code.model.Task;
import com.todo.rails.elite.starter.code.repository.TaskRepository;
import com.todo.rails.elite.starter.code.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class Errorhandlingtest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task sampleTask;

    @BeforeEach
    void setUp() {
        // TODO: Initialize mocks
        MockitoAnnotations.openMocks(this);
        sampleTask = new Task("Sample Task", "This is a sample task.", false, LocalDate.now());
    }

    @Test
    void getTaskById_NotFound() {
        // TODO: Mock repository to simulate task not found
        // TODO: Assert that appropriate exception is thrown
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> taskService.getTaskById(99L));

        assertEquals("Task not found", exception.getMessage());
    }

    // TODO: Add more tests for other error scenarios
    @Test
    void getTaskByTitle_NotFound() {
        when(taskRepository.findByTitle("Missing")).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> taskService.getTaskByTitle("Missing"));

        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void addTask_AlreadyExists() {
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.of(sampleTask));

        Exception exception = assertThrows(RuntimeException.class, () -> taskService.addTask(sampleTask));

        assertEquals("Task already exists", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void updateTask_NotFound() {
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> taskService.updateTask(sampleTask));

        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void deleteTask_NotFound() {
        when(taskRepository.findByTitle(sampleTask.getTitle())).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> taskService.deleteTask(sampleTask));

        assertEquals("Task not found", exception.getMessage());
        verify(taskRepository, never()).delete(any(Task.class));
    }
}
