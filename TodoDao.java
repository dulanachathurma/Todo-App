package org.example.dao;

import org.example.model.Todo;

import java.util.ArrayList;
import java.util.List;

public class TodoDao {
    private final List<Todo> todoList = new ArrayList<>();
    private int idCounter = 1;

    public boolean createTodo(Todo todo) {
        if (todo == null) return false;

        todo.setId(idCounter++);
        todoList.add(todo);
        return true;
    }

    public List<Todo> getAllTodos() {
        return new ArrayList<>(todoList);
    }

    public Todo getTodoById(int id) {
        for (Todo todo : todoList) {
            if (todo.getId() == id) {
                return todo;
            }
        }
        return null;
    }

    public boolean deleteTodo(int id) {
        Todo todo = getTodoById(id);
        if (todo != null) {
            todoList.remove(todo);
            return true;
        }
        return false;
    }
}
