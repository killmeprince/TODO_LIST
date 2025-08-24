package org.example.service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.dto.TaskDto;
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

    public void addTask(TaskDto taskDto) {
        if (LocalDateTime.now().isAfter(taskDto.getDeadline()))
            throw new IllegalArgumentException("Deadline must be in the future");
        Task taskToAdd = new Task.TaskBuilder()
                .withId(taskDto.getId())
                .withName(taskDto.getName())
                .withDescription(taskDto.getDescription())
                .withDeadLine(taskDto.getDeadline())
                .withStatus(taskDto.getStatus())
                .build();

        taskRepository.save(taskToAdd);
        out.println("Task added: " + taskToAdd.getName());
    }

    public void editTask(TaskDto taskDto) {
        Task editedTask = taskRepository.findById(taskDto.getId());
        editedTask.setId(taskDto.getId());
        editedTask.setName(taskDto.getName());
        editedTask.setDescription(taskDto.getDescription());
        editedTask.setDeadline(taskDto.getDeadline());
        editedTask.setStatus(taskDto.getStatus());

        taskRepository.update(taskDto.getId(), editedTask);
    }

    public void changeStatus(int prevTaskId, Status newStatus) {
        Task editedTask = taskRepository.findById(prevTaskId);
        editedTask.setStatus(newStatus);

        taskRepository.update(
                prevTaskId,
                editedTask);
        out.println("New status: " + newStatus);
    }

    public List<Task> listAllTasks() {
        return taskRepository.findAll().stream().toList();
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

    public void deleteTask(int id) {
        Task task = taskRepository.findById(id);
        task.setDeleted(true);
        taskRepository.update(id, task);
    }
}
