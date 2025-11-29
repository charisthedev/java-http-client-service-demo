package org.example.todo;

import java.io.IOException;
import java.util.List;

public interface TodoService {
    List<Todo> fetchTodos() throws IOException, InterruptedException;

    Todo getTodoById(int id) throws IOException, InterruptedException, TodoNotFoundException;

    String createTodo(Todo todo) throws IOException, InterruptedException;

    String updateTodo(int id, Todo todo) throws IOException, InterruptedException;

    String deleteTodo(int id) throws IOException, InterruptedException;
}
