package com.egjarabo.testing;

import com.egjarabo.testing.model.Task;
import com.egjarabo.testing.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * END-TO-END (E2E) TEST: Tests the entire application flow.
 * - OBJECTIVE: Ensure all layers (Controller, Service, Repository) work together.
 * - SCOPE: Full application context on a real random port. "Black-box" testing.
 * - MOCKING: None. It uses the real server and the real database.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TaskE2ETest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private TaskRepository repository; // We need this to "prepare" the database

    @Test
    void shouldCompleteExistingTask() {
        // GIVEN: We manually insert a task into the database to have something to update
        Task taskInDb = repository.save(new Task(null, "Manual Task for E2E", false));
        Long taskId = taskInDb.getId();

        // WHEN: We call the only available endpoint via HTTP
        String url = "http://localhost:" + port + "/api/tasks/" + taskId + "/complete";

        // We use 'exchange' to perform the PUT and capture the response body
        ResponseEntity<Task> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                null,
                Task.class
        );

        // THEN: Verify the response and the actual change
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getCompleted()).isTrue();
        assertThat(response.getBody().getTitle()).isEqualTo("Manual Task for E2E");
    }
}
