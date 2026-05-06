package com.telstra.assignment.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.telstra.assignment.dto.TaskDto;
import com.telstra.assignment.exception.TaskNotFoundException;
import com.telstra.assignment.model.Task;

@Service
public class TaskManagementService {

    private final Map<Long, Task> taskStore = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public Task create(TaskDto request) {
        Long id = idGenerator.incrementAndGet();
        Task task = new Task(id, request.getTitle(), request.getStatus());
        taskStore.put(id, task);
        return task;
    }

    public List<Task> getAll() {
        return new ArrayList<>(taskStore.values());
    }

    public Task getById(Long id) {
        Task task = taskStore.get(id);
        if (task == null) {
            throw new TaskNotFoundException("Task not found with id " + id);
        }
        return task;
    }

    public Task update(Long id, TaskDto request) {
        Task task = getById(id);
        task.setTitle(request.getTitle());
        task.setStatus(request.getStatus());
        return task;
    }

    public void delete(Long id) {
        if (!taskStore.containsKey(id)) {
            throw new TaskNotFoundException("Task not found with id " + id);
        }
        taskStore.remove(id);
    }
}

