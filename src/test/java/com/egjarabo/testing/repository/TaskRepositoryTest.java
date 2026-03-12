package com.egjarabo.testing.repository;
import com.egjarabo.testing.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * INTEGRATION TEST (Persistence Layer): Focuses on the communication with the Database.
 * - OBJECTIVE: Ensure JPA entities are correctly mapped and queries work as expected.
 * - SCOPE: Data layer only (using @DataJpaTest). It starts an in-memory H2 database.
 * - MOCKING: None. We use the real repository and a real (in-memory) database.
 */
@DataJpaTest
public class TaskRepositoryTest {
    @Autowired
    private TaskRepository repository;

    @Test
    void shouldPersistTaskInDatabase() {
        // GIVEN: A new task object
        Task task = new Task(null, "Test Integracion", false);

        // WHEN: Saving it through the real repository
        Task saved = repository.save(task);

        // THEN: It should have a generated ID and be retrievable from the DB
        assertThat(saved.getId()).isNotNull();
        assertThat(repository.findById(saved.getId())).isPresent();
    }
}
