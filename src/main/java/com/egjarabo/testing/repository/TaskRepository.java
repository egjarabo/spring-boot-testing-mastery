package com.egjarabo.testing.repository;

import com.egjarabo.testing.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
