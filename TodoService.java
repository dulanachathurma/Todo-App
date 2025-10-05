package org.example.service;

import org.example.dao.TodoDao;
import org.example.model.Todo;

import java.util.List;

public class TodoService {
    private final TodoDao todoDao;

    public TodoService() {
        this.todoDao = new TodoDao();
    }

    public boolean addTodo(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty");
            return false;
        }

        Todo todo = new Todo(title, description, false);
        return todoDao.createTodo(todo);
    }


    public List<Todo> getAllTodos() {
        return todoDao.getAllTodos();
    }

    public boolean markAsComplete(int id) {
        Todo todo = todoDao.getTodoById(id);
        if (todo != null) {
            todo.setCompleted(true);
            return true;
        }
        return false;
    }

    public boolean markAsIncomplete(int id) {
        Todo todo = todoDao.getTodoById(id);
        if (todo != null) {
            todo.setCompleted(false);
            return true;
        }
        return false;
    }

    public boolean deleteTodo(int id) {
        return todoDao.deleteTodo(id);
    }
}
