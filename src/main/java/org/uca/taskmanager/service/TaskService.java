package org.uca.taskmanager.service;

import org.uca.taskmanager.exception.TaskNotFoundException;
import org.uca.taskmanager.model.Task;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final Map<Long, Task> tasks = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Task addTask(Task task) {
        if (task.getId() == null) {
            task.setId(counter.getAndIncrement());
        }
        tasks.put(task.getId(), task);
        return task;
    }

    public void deleteTask(Long id) {
        if (!tasks.containsKey(id)) {
            throw new TaskNotFoundException(id);
        }
        tasks.remove(id);
    }

    public Task getTaskById(Long id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new TaskNotFoundException(id);
        }
        return task;
    }
}