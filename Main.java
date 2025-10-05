package org.example;

import org.example.controller.TodoController;

public class Main {
    public static void main(String[] args) {
        TodoController todoController = new TodoController();
        todoController.start();
    }
}
