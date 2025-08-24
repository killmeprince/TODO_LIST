package org.example;

import org.example.controller.TaskController;
import org.example.dto.TaskDto;
import org.example.model.Status;
import org.example.model.Task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import static java.lang.System.*;

public final class Main {

    private static final Scanner scanner = new Scanner(in);
    private static final TaskController taskController = new TaskController();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd:MM:yyyy HH:mm");

    public static void main(final String... args) {
        out.println("********* WHAT TODO APP ==========");
        boolean running = true;

        out.println("PLZ LOGIN OR REGISTER");

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "add" -> handleAdd();
                case "list" -> handleList();
                case "edit" -> handleEdit();
                case "delete" -> handleDelete();
                case "status" -> handleChangeStatus();
                case "filter" -> handleFilter();
                case "sort" -> handleSort();
                case "exit" -> {
                    out.println("exiting");
                    running = false;
                }
                default -> out.println("Unknown command, try again ");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        out.println("\nChoose command:");
        out.println(" add    - Add new task");
        out.println(" list   - Show all tasks");
        out.println(" edit   - Edit existing task");
        out.println(" delete - Delete task by id");
        out.println(" status - Change task status");
        out.println(" filter - Show tasks by status");
        out.println(" sort   - Sort tasks");
        out.println(" exit   - Exit program");
        out.print(">>> ");
    }

    private static void handleAdd() {
        TaskDto dto = new TaskDto();

        out.print("Enter task name: ");
        dto.setName(scanner.nextLine());

        out.print("Enter description: ");
        dto.setDescription(scanner.nextLine());

        out.print("Enter deadline (dd:MM:yyyy HH:mm): ");
        dto.setDeadline(LocalDateTime.parse(scanner.nextLine(), formatter));

        dto.setStatus(Status.TODO);
        dto.setCreationDate(LocalDateTime.now());

        taskController.addTask(dto);
        out.println("Task added successfully");
    }

    private static void handleList() {
        List<Task> tasks = taskController.listAllTasks();
        if (tasks.isEmpty()) {
            out.println("No tasks added");
            return;
        }
        tasks.forEach(task -> out.printf("[%d] %s | %s | deadline: %s | status: %s%n",
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getDeadline().format(formatter),
                task.getStatus()));
    }

    private static void handleEdit() {
        out.print("Enter task id to edit: ");
        int id = Integer.parseInt(scanner.nextLine());

        TaskDto dto = new TaskDto();
        dto.setId(id);

        out.print("New name: ");
        dto.setName(scanner.nextLine());

        out.print("New description: ");
        dto.setDescription(scanner.nextLine());

        out.print("New deadline (dd:MM:yyyy HH:mm): ");
        dto.setDeadline(LocalDateTime.parse(scanner.nextLine(), formatter));

        out.print("New status (TODO/IN_PROGRESS/DONE): ");
        dto.setStatus(Status.valueOf(scanner.nextLine().toUpperCase()));

        taskController.editTask(dto);
        out.println("Task updated successfully!");
    }

    private static void handleDelete() {
        out.print("Enter task id to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        taskController.listAllTasks()
                .stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .ifPresentOrElse(
                        task -> {
                            taskController.listAllTasks().remove(task);
                            out.println("Task deleted");
                        },
                        () -> out.println("Task not found")
                );
    }

    private static void handleChangeStatus() {
        out.print("Enter task id: ");
        int id = Integer.parseInt(scanner.nextLine());

        out.print("Enter new status (TODO/IN_PROGRESS/DONE): ");
        Status newStatus = Status.valueOf(scanner.nextLine().toUpperCase());

        taskController.changeStatus(id, newStatus);
    }

    private static void handleFilter() {
        out.print("Enter status (TODO/IN_PROGRESS/DONE): ");
        Status status = Status.valueOf(scanner.nextLine().toUpperCase());

        List<Task> tasks = taskController.filterByStatus(status);
        if (tasks.isEmpty()) {
            out.println("No tasks with status " + status);
            return;
        }
        tasks.forEach(task -> out.printf("[%d] %s | %s | %s%n",
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getStatus()));
    }

    private static void handleSort() {
        out.println("Sort by: 1 - deadline | 2 - status");
        String option = scanner.nextLine();

        List<Task> tasks = switch (option) {
            case "1" -> taskController.sortByDeadline();
            case "2" -> taskController.sortByStatus(Status.TODO);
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
