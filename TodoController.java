package org.example.controller;

import org.example.service.TodoService;
import org.example.model.Todo;

import java.util.List;
import java.util.Scanner;

public class TodoController {
    private final TodoService todoService;
    private final Scanner scanner;

    public TodoController() {
        this.todoService = new TodoService();
        this.scanner = new Scanner(System.in);
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException exception) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    public void start() {
        while (true) {
            System.out.println("=========================");
            System.out.println("|| Welcome to Todo App ||");
            System.out.println("=========================");
            System.out.println("You have the following options:");
            System.out.println(" 1 - Insert a new Todo");
            System.out.println(" 2 - Get all Todos");
            System.out.println(" 3 - Mark Todo as Complete");
            System.out.println(" 4 - Mark Todo as Incomplete");
            System.out.println(" 5 - Delete a Todo");
            System.out.println(" 6 - Exit the program");
            System.out.print("Please enter your choice: ");

            int choice = getChoice();

            switch (choice) {
                case 1:
                    addTodo();
                    break;
                case 2:
                    getAllTodos();
                    break;
                case 3:
                    updateTodoStatus(true);
                    break;
                case 4:
                    updateTodoStatus(false);
                    break;
                case 5:
                    deleteTodo();
                    break;
                case 6:
                    System.out.println("Thank you for using the Todo App!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }
    }

    private void addTodo() {
        System.out.print("Enter a todo title: ");
        String title = scanner.nextLine();

        System.out.print("Enter a todo description: ");
        String description = scanner.nextLine();

        boolean success = todoService.addTodo(title, description);

        if (success) {
            System.out.println("Successfully added a new todo.");
        } else {
            System.out.println("Failed to add todo.");
        }
    }

    private void getAllTodos() {
        List<Todo> todos = todoService.getAllTodos();

        if (todos.isEmpty()) {
            System.out.println("No todos found.");
        } else {
            System.out.println("Todos:");
            for (Todo todo : todos) {
                System.out.println(todo);
            }
        }
    }

    private void updateTodoStatus(boolean complete) {
        System.out.print("Enter the ID of the Todo: ");
        int id = getChoice();

        boolean success = complete
                ? todoService.markAsComplete(id)
                : todoService.markAsIncomplete(id);

        if (success) {
            System.out.println("Todo status updated successfully.");
        } else {
            System.out.println("Failed to update todo status.");
        }
    }

    private void deleteTodo() {
        System.out.print("Enter the ID of the Todo to delete: ");
        int id = getChoice();

        boolean success = todoService.deleteTodo(id);

        if (success) {
            System.out.println("Todo deleted successfully.");
        } else {
            System.out.println("Failed to delete todo.");
        }
    }
}
