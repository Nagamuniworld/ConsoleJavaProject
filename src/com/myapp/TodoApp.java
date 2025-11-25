package com.myapp;

import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String name;
    private boolean completed;

    public Task(String name) {
        this.name = name;
        this.completed = false;
    }

    public void markCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return (completed ? "[✔] " : "[ ] ") + name;
    }
}

public class TodoApp {

    private static ArrayList<Task> tasks = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        String next;

        do {
            System.out.println("\n==== TO-DO LIST ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter number: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter task name: ");
                    String name = sc.nextLine();
                    tasks.add(new Task(name));

                    System.out.println("\nTask added successfully!");

                    // ASK TO PRESS B
                    System.out.println("\nEnter the value:");
                    System.out.println("B → Continue");
                    next = sc.nextLine();

                    if (next.equalsIgnoreCase("B")) {
                        showNextOptionsAfterAdd();
                    }
                }

                case 2 -> {
                    System.out.println("\nYour Tasks:");
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks found!");
                    } else {
                        int i = 1;
                        for (Task t : tasks) {
                            System.out.println(i++ + ". " + t);
                        }
                    }

                    // ASK TO PRESS B
                    System.out.println("\nEnter the value:");
                    System.out.println("B → Continue");
                    next = sc.nextLine();

                    if (next.equalsIgnoreCase("B")) {
                        showNextOptionsAfterView();
                    }
                }

                case 3 -> {
                    System.out.print("Enter task number to mark complete: ");
                    int index = sc.nextInt() - 1;
                    sc.nextLine();

                    if (index >= 0 && index < tasks.size()) {
                        tasks.get(index).markCompleted();
                        System.out.println("\nTask completed successfully!");

                        // ASK TO PRESS B
                        System.out.println("\nEnter the value:");
                        System.out.println("B → Continue");
                        next = sc.nextLine();

                        if (next.equalsIgnoreCase("B")) {
                            showNextOptionsAfterComplete();
                        }

                    } else {
                        System.out.println("Invalid task number!");
                    }
                }

                case 4 -> {
                    System.out.print("Enter task number to delete: ");
                    int index = sc.nextInt() - 1;
                    sc.nextLine();

                    if (index >= 0 && index < tasks.size()) {
                        tasks.remove(index);
                        System.out.println("\nTask deleted successfully!");

                        // ASK TO PRESS B
                        System.out.println("\nEnter the value:");
                        System.out.println("B → Continue");
                        next = sc.nextLine();

                        if (next.equalsIgnoreCase("B")) {
                            showNextOptionsAfterDelete();
                        }

                    } else {
                        System.out.println("Invalid task number!");
                    }
                }

                case 5 -> System.out.println("Exiting… Goodbye!");

                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // ---- NEW MENUS ----
    private static void showNextOptionsAfterAdd() {
        System.out.println("\nWhat do you want to do next?");
        System.out.println("Enter the value:");
        System.out.println("2 → View tasks");
        System.out.println("3 → Update (Mark Complete)");
        System.out.println("4 → Delete task");
        System.out.println("5 → Exit");
    }

    private static void showNextOptionsAfterView() {
        System.out.println("\nEnter the value:");
        System.out.println("1 → Add task");
        System.out.println("3 → Update (Mark Complete)");
        System.out.println("4 → Delete task");
        System.out.println("5 → Exit");
    }

    private static void showNextOptionsAfterComplete() {
        System.out.println("\nEnter the value:");
        System.out.println("2 → View tasks");
        System.out.println("4 → Delete task");
        System.out.println("5 → Exit");
    }

    private static void showNextOptionsAfterDelete() {
        System.out.println("\nEnter the value:");
        System.out.println("2 → View tasks");
        System.out.println("1 → Add new task");
        System.out.println("5 → Exit");
    }
}
