package com.api.demo.controller;

import com.api.demo.dto.TaskDTO;
import com.api.demo.model.Task;
import com.api.demo.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service) { this.service = service; }

    @GetMapping
    public List<TaskDTO> all() {
        return service.all().stream().map(t -> new TaskDTO(t.getId(), t.getTitle(), t.isCompleted())).collect(Collectors.toList());
    }

    @PostMapping
    public TaskDTO create(@RequestBody TaskDTO dto) {
        Task t = new Task();
        t.setTitle(dto.title());
        t.setCompleted(dto.completed());
        Task saved = service.save(t);
        return new TaskDTO(saved.getId(), saved.getTitle(), saved.isCompleted());
    }

    @PutMapping("/{id}")
    public TaskDTO update(@PathVariable Long id, @RequestBody TaskDTO dto) {
        Task t = new Task();
        t.setId(id);
        t.setTitle(dto.title());
        t.setCompleted(dto.completed());
        Task saved = service.save(t);
        return new TaskDTO(saved.getId(), saved.getTitle(), saved.isCompleted());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
