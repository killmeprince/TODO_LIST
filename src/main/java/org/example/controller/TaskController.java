package org.example.controller;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.dto.TaskDto;
import org.example.model.Status;

import org.example.model.Task;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;

import java.util.List;

@NoArgsConstructor
public class TaskController {

    private final TaskService taskService = new TaskService(new TaskRepository());

    public void addTask(TaskDto taskDto) {
        taskService.addTask(taskDto);
    }
    public void editTask(TaskDto taskDto) {
        taskService.editTask(taskDto);
    }
    public void changeStatus(int id, Status newStatus) {
        taskService.changeStatus(id,newStatus);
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
}
