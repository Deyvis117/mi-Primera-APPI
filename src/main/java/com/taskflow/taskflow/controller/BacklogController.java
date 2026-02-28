package com.taskflow.taskflow.controller;

import com.taskflow.taskflow.dto.CreateTaskRequest;
import com.taskflow.taskflow.model.Task;
import com.taskflow.taskflow.service.BacklogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/backlog")
public class BacklogController {

    private final BacklogService backlogService;

    public BacklogController(BacklogService backlogService) {
        this.backlogService = backlogService;
    }

    // POST /backlog/tasks -> crear
    @PostMapping("/tasks")
    public ResponseEntity<?> create(@RequestBody CreateTaskRequest req) {
        try {
            Task created = backlogService.create(req);
            return ResponseEntity.status(HttpStatus.CREATED).body(created); // 201
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
        }
    }

    // GET /backlog/tasks -> listar
    @GetMapping("/tasks")
    public ResponseEntity<List<Task>> list() {
        return ResponseEntity.ok(backlogService.list()); // 200
    }

    // GET /backlog/tasks/{id} -> obtener por id
    @GetMapping("/tasks/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        try {
            Task task = backlogService.getById(id);
            return ResponseEntity.ok(task); // 200
        } catch (IllegalArgumentException e) {
            if ("NOT_FOUND".equals(e.getMessage())) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found"); // 404
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
        }
    }

    // DELETE /backlog/tasks/{id} -> eliminar
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        try {
            backlogService.deleteById(id);
            return ResponseEntity.noContent().build(); // 204
        } catch (IllegalArgumentException e) {
            if ("NOT_FOUND".equals(e.getMessage())) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found"); // 404
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
        }
    }
}