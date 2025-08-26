package org.example.handler;

import org.example.controller.TaskController;
import org.example.model.Status;
import org.example.model.Task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import static java.lang.System.*;

public final class TaskHandler {

    private final TaskController taskController;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd:MM:yyyy HH:mm");

    public TaskHandler(TaskController taskController) {
        this.taskController = taskController;
    }

    public void handleAdd(Scanner scanner) {
        out.println("Enter the task name: ");
        final String name = scanner.nextLine();

        System.out.print("Enter description: ");
        final String description = scanner.nextLine();

        System.out.print("Enter deadline (dd:MM:yyyy HH:mm): ");
        final LocalDateTime deadline = LocalDateTime.parse(scanner.nextLine(),
                DateTimeFormatter.ofPattern("dd:MM:yyyy HH:mm"));

        final Task task = new Task.TaskBuilder()
                .withName(name)
                .withDescription(description)
                .withDeadLine(deadline)
                .withStatus(Status.TODO)
                .build();
        taskController.addTask(task);
        out.printf("task %s added successfully ", name);
    }

    public void handleList() {

        List<Task> allTasks = taskController.listAllTasks();

        if (allTasks.isEmpty()) {
            out.println("no tasks yet");
            return;
        }
        allTasks.forEach(task -> out.printf("[%d] %s | %s | deadline: %s | status %s%n",
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getDeadline(),
                task.getStatus()
        ));
    }

    public void handleEdit(Scanner scanner) {
        out.print("Enter task id to edit: ");
        int id = Integer.parseInt(scanner.nextLine());

        Task task = taskController.findTask(id);
        if (task == null) {
            out.println("Task not found!");
            return;
        }

        out.print("New name (old: " + task.getName() + "): ");
        final String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) task.setName(newName);

        out.print("New description (old: " + task.getDescription() + "): ");
        final String newDesc = scanner.nextLine().trim();
        if (!newDesc.isEmpty()) task.setDescription(newDesc);

        out.print("New deadline (dd:MM:yyyy HH:mm) (old: " + task.getDeadline().format(formatter) + "): ");
        final String deadlineInput = scanner.nextLine().trim();
        if (!deadlineInput.isEmpty())
            task.setDeadline(LocalDateTime.parse(deadlineInput, formatter));

        out.print("New status (TODO // IN_PROGRESS // DONE) (old: " + task.getStatus() + "): ");
        final String statusInput = scanner.nextLine().trim();
        if (!statusInput.isEmpty()) {
            try {
                task.setStatus(Status.valueOf(statusInput.toUpperCase()));
            } catch (IllegalArgumentException e) {
                out.println("Invalid status. Keeping previous value.");
            }
        }

        taskController.editTask(task);
        out.println("Task updated successfully!");
    }

    public void handleDelete(Scanner scanner) {
        out.print("Enter task id to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        out.print("Enter task delete option(SOFT - false // hard - true): ");
        final boolean option = scanner.nextBoolean();

        taskController.deleteTask(id, option);
        out.println("Task deleted successfully!");
    }

    public void handleChangeStatus(Scanner scanner) {
        out.print("Enter task id: ");
        final int id = Integer.parseInt(scanner.nextLine());

        out.print("Enter new status (TODO // IN_PROGRESS // DONE): ");
        final String statusInput = scanner.nextLine().trim();

        try {
            final Status newStatus = Status.valueOf(statusInput.toUpperCase());
            taskController.changeStatus(id, newStatus);
            out.println("Task status updated!");
        } catch (IllegalArgumentException e) {
            out.println("Invalid status. Try again ");
        }
    }

    public void handleFilter(Scanner scanner) {
        out.print("Enter status (TODO / IN_PROGRESS / DONE): ");
        final String statusInput = scanner.nextLine().trim();

        try {
            final Status status = Status.valueOf(statusInput.toUpperCase());
            final List<Task> tasks = taskController.filterByStatus(status);
            if (tasks.isEmpty()) {
                out.println("No tasks with status " + status);
                return;
            }
            tasks.forEach(task -> out.printf("[%d] %s | %s | %s%n",
                    task.getId(),
                    task.getName(),
                    task.getDescription(),
                    task.getStatus()));
        } catch (IllegalArgumentException e) {
            out.println("Invalid status.");
        }
    }

    public void handleSort(Scanner scanner) {
        out.println("Sort by: 1 - deadline | 2 - status");
        final String option = scanner.nextLine();

        final List<Task> tasks = switch (option) {
            case "1" -> taskController.sortByDeadline();
            case "2" -> {
                out.println("Enter the status to sort");
                out.println("TODO // IN_PROGRESS // DONE");
                final String statusOption = scanner.nextLine();

                yield taskController.sortByStatus(Status.valueOf(statusOption));
            }
            default -> {
                out.println("Wrong option");
                yield List.of();
            }
        };

        tasks.forEach(task -> out.printf("[%d] %s | %s | deadline: %s | status: %s%n",
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getDeadline().format(formatter),
                task.getStatus()));
    }

}
