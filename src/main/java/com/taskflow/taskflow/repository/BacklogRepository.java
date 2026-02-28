package com.taskflow.taskflow.repository;

import com.taskflow.taskflow.model.Task;
import org.springframework.stereotype.Repository;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Repository
public class BacklogRepository {

    private final LinkedList<Task> tasks = new LinkedList<>();

    public Task save(Task task) {
        tasks.add(task);
        return task;
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Optional<Task> findById(String id) {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst();
    }

    public boolean deleteById(String id) {
        return tasks.removeIf(task -> task.getId().equals(id));
    }
}