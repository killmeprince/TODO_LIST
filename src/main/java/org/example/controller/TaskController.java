package org.example.controller;

import lombok.NoArgsConstructor;

import org.example.model.Status;

import org.example.model.Task;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;

import java.util.List;

@NoArgsConstructor
public class TaskController {

    private final TaskService taskService = new TaskService(new TaskRepository());

    public void addTask(Task task) {
        taskService.addTask(task);
    }

    //1 - soft delete, 2 - hard delete
    public void deleteTask(int id, boolean isHard) {
        if (isHard) taskService.hardDeleteTask(id);
        else taskService.softDeleteTask(id);
    }

    public void editTask(Task task) {
        taskService.editTask(task);
    }

    public void changeStatus(int id, Status newStatus) {
        taskService.changeStatus(id, newStatus);
    }

    public List<Task> filterByStatus(Status status) {
        return taskService.filterByStatus(status);
    }

    public List<Task> listAllTasks() {
        return taskService.listAllTasks();
    }

    public List<Task> sortByStatus(Status status) {
        return taskService.sortByStatus(status);
    }

    public List<Task> sortByDeadline() {
        return taskService.sortByDeadline();
    }
    public Task findTask(int id) {
        return taskService.findTask(id);
    }
}
