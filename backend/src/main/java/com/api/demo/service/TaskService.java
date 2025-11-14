package com.api.demo.service;

import com.api.demo.model.Task;
import com.api.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repo;
    public TaskService(TaskRepository repo) { this.repo = repo; }

    public List<Task> all() { return repo.findAll(); }
    public Task save(Task t) { return repo.save(t); }
    public void delete(Long id) { repo.deleteById(id); }
}
