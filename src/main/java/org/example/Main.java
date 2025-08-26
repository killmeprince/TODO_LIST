package org.example;

import org.example.controller.TaskController;

import org.example.handler.TaskHandler;

import java.util.Scanner;


public final class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskHandler taskHandler = new TaskHandler(new TaskController());

    public static void main(final String... args) {
        System.out.println("********* WHAT TODO APP ==========");
        boolean running = true;

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "add" -> taskHandler.handleAdd(scanner);
                case "list" -> taskHandler.handleList();
                case "edit" -> taskHandler.handleEdit(scanner);
                case "delete" -> taskHandler.handleDelete(scanner);
                case "status" -> taskHandler.handleChangeStatus(scanner);
                case "filter" -> taskHandler.handleFilter(scanner);
                case "sort" -> taskHandler.handleSort(scanner);
                case "exit" -> running = false;
                default -> System.out.println("Unknown command, try again ");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nChoose command:");
        System.out.println(" add - Add new task");
        System.out.println(" list - Show all tasks");
        System.out.println(" edit - Edit existing task");
        System.out.println(" delete - Delete task by id");
        System.out.println(" status - Change task status");
        System.out.println(" filter - Show tasks by status");
        System.out.println(" sort - Sort tasks");
        System.out.println(" exit - Exit program");
        System.out.print(">>> ");
    }
}
