package com.egjarabo.testing.service;

import com.egjarabo.testing.model.Task;
import com.egjarabo.testing.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * UNIT TEST: Focuses on testing the business logic of TaskService in isolation.
 * - OBJECTIVE: Verify that the completeTask method changes the status correctly.
 * - SCOPE: Only the service layer. No Spring context or database is loaded.
 * - MOCKING: We mock TaskRepository because we don't need real DB access;
 * we only want to verify the logic inside the service.
 */
@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void shouldCompleteTaskSuccessfully() {
        // GIVEN: A task exists in the database (simulated by the mock)
        Task mockTask = new Task(1L, "Test Unitario", false);
        when(repository.findById(1L)).thenReturn(Optional.of(mockTask));
        when(repository.save(any(Task.class))).thenAnswer(i -> i.getArguments()[0]);

        // WHEN: We call the service method to complete the task
        Task result = service.completeTask(1L);

        // THEN: The task status must be 'true' and the repository 'save' should be called once
        assertTrue(result.getCompleted(), "The task should be marked as completed");
        verify(repository, times(1)).save(any());
    }
}
