package com.taskflow.taskflow.service;

import com.taskflow.taskflow.dto.CreateTaskRequest;
import com.taskflow.taskflow.model.Task;
import com.taskflow.taskflow.repository.BacklogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BacklogService {

    private final BacklogRepository backlogRepository;

    public BacklogService(BacklogRepository backlogRepository) {
        this.backlogRepository = backlogRepository;
    }

    public Task create(CreateTaskRequest req) {
        if (req == null || req.getTitle() == null || req.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("title is required");
        }
        Task task = new Task(req.getTitle().trim());
        return backlogRepository.save(task);
    }

    public List<Task> list() {
        return backlogRepository.findAll();
    }

    public Task getById(String id) {
        return backlogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NOT_FOUND"));
    }

    public void deleteById(String id) {
        boolean deleted = backlogRepository.deleteById(id);
        if (!deleted) {
            throw new IllegalArgumentException("NOT_FOUND");
        }
    }
}