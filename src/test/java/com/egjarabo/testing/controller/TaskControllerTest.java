package com.egjarabo.testing.controller;

import com.egjarabo.testing.model.Task;
import com.egjarabo.testing.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * WEB SLICE TEST: Focuses on the API layer (Controller).
 * - OBJECTIVE: Verify HTTP endpoints, JSON serialization, and status codes.
 * - SCOPE: Only the web layer. Does not start the full application context.
 * - MOCKING: We use @MockitoBean to replace the TaskService. We don't care
 * about the logic here, only that the Controller calls the service and returns JSON.
 */
@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc; // Tool to perform HTTP requests without a server

    @MockitoBean
    private TaskService service;

    @Test
    void shouldReturnOkWhenCompletingTask() throws Exception {
        // GIVEN: The service is told to return a specific task
        Task task = new Task(1L, "Test Web", true);
        when(service.completeTask(1L)).thenReturn(task);

        // WHEN: We perform a PUT request to the endpoint
        mockMvc.perform(put("/api/tasks/1/complete"))
                // THEN: The status should be 200 OK and the JSON should contain the data
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completed").value(true))
                .andExpect(jsonPath("$.title").value("Test Web"));
    }
}
