package org.example.repository;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import org.example.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.System.*;


public class TaskRepository {
    private final Map<Integer, Task> toDoList = new HashMap<>();

    public void save(Task task) {

        final Integer key = task.getId();
        toDoList.put(key, task);
        out.println(task.getName() + " saved | from task repository");
    }

    public Task findById(int id) {
        return toDoList.get(id);

    }

    public void delete(int id) {
        Task task = findById(id);
        task.setDeleted(true);
    }

    public List<Task> findAll() {
//        final List<Task> taskList = new ArrayList<>();
//        for (Map.Entry<Integer, Task> taskEntry : toDoList.entrySet()) {
//            taskList.add(taskEntry.getValue());
//        }
//        return taskList;
        return new ArrayList<>(toDoList.values());
    }

    //TODO
    public void update(int prevTaskId, Task updatedTask) {
        if (!toDoList.containsKey(prevTaskId)) throw new IllegalArgumentException("Task not found");
        toDoList.put(prevTaskId, updatedTask);
    }
}
