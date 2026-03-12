package com.egjarabo.testing.service;

import com.egjarabo.testing.model.Task;
import com.egjarabo.testing.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;


    public Task completeTask(Long id) {
        Task task = repository.findById(id).
                orElseThrow(() -> new RuntimeException("Task not found"));
        task.setCompleted(true);
        return repository.save(task);
    }
}
