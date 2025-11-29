package org.example.todo;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

public interface TodoService {
    List<Todo> fetchTodos() throws IOException, InterruptedException;

    Todo getTodoById(int id) throws IOException, InterruptedException, TodoNotFoundException;

    HttpResponse<String> createTodo(Todo todo) throws IOException, InterruptedException;

    HttpResponse<String> updateTodo(int id, Todo todo) throws IOException, InterruptedException;

    HttpResponse<String> deleteTodo(int id) throws IOException, InterruptedException;
}
