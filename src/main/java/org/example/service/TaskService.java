package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Getter;

import org.example.model.Status;
import org.example.model.Task;
import org.example.repository.TaskRepository;

import java.time.LocalDateTime;

import java.util.List;

import static java.lang.System.*;

@Getter
@AllArgsConstructor
public final class TaskService {

    private final TaskRepository taskRepository;

    public void addTask(Task task) {
        if (LocalDateTime.now().isAfter(task.getDeadline()))
            throw new IllegalArgumentException("Deadline must be in the future");
        taskRepository.save(task);
    }

    public void editTask(Task task) {
        final Task editedTask = taskRepository.findById(task.getId());
        editedTask.setName(task.getName());
        editedTask.setDescription(task.getDescription());
        editedTask.setDeadline(task.getDeadline());
        editedTask.setStatus(task.getStatus());

        taskRepository.update(task.getId(), editedTask);
    }

    public void changeStatus(int prevTaskId, Status newStatus) {
        final Task editedTask = taskRepository.findById(prevTaskId);
        editedTask.setStatus(newStatus);

        taskRepository.update(
                prevTaskId,
                editedTask);
    }

    public List<Task> listAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> filterByStatus(Status status) {
        return taskRepository.findAll().stream().filter(task -> task.getStatus() == status).toList();
    }

    public List<Task> sortByDeadline() {
        return taskRepository.findAll().stream().sorted((o1, o2) -> o2.getDeadline().compareTo(o1.getDeadline())).toList();
    }

    public List<Task> sortByStatus(Status status) {
        return filterByStatus(status).stream().sorted((o1, o2) -> o2.getStatus().compareTo(o1.getStatus())).toList();
    }

    public void softDeleteTask(int id) {
        taskRepository.softDelete(id);
    }
    public void hardDeleteTask(int id) {
        taskRepository.hardDelete(id);
    }
    public Task findTask(int id) {
        return taskRepository.findById(id);
    }
}
