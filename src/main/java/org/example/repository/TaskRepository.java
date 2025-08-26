package org.example.repository;

import org.example.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskRepository {
    private final Map<Integer, Task> toDoList = new HashMap<>();

    public void save(Task task) {
        final Integer key = task.getId();
        if (toDoList.containsKey(key)) {
            throw new IllegalArgumentException("Task with id " + key + " already exists");
        }
        toDoList.put(key, task);
    }

    public Task findById(int id) {
        return toDoList.get(id);

    }

    public void softDelete(int id) {
        Task task = findById(id);
        task.setDeleted(true);

    }
    public void hardDelete(int id) {
        toDoList.remove(id);
    }

    public List<Task> findAll() {
        return new ArrayList<>(toDoList
                .values()
                .stream()
                .filter(x -> !x.isDeleted())
                .toList());
    }
    public List<Task> findAllSoftDeleted() {
        return new ArrayList<>(toDoList
                .values()
                .stream()
                .filter(Task::isDeleted)
                .toList());
    }
    public void update(int prevTaskId, Task updatedTask) {
        if (!toDoList.containsKey(prevTaskId)) throw new IllegalArgumentException("Task not found");
        toDoList.put(prevTaskId, updatedTask);
    }
}
