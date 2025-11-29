package org.example.todo;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TodoClientTest {

    TodoClient todoClient = new TodoClient();

    @Test
    void fetchTodos() throws IOException , InterruptedException {
        List<Todo> todos = todoClient.fetchTodos();
        assertEquals(200,todos.size());
    }

    @Test
    void getTodoById() throws IOException, InterruptedException, TodoNotFoundException {
        Todo todo = todoClient.getTodoById(1);
        assertEquals(1,todo.id());
        assertEquals(1,todo.userId());
        assertEquals("delectus aut autem",todo.title());
        assertFalse(todo.completed());
    }

    @Test
    void getTodoById_NotFound() {
        Exception exception = assertThrows(TodoNotFoundException.class, () -> {
            todoClient.getTodoById(9999);
        });
    }

    @Test
    void createTodo() throws IOException, InterruptedException {
        Todo newTodo = new Todo(1, null, "New Todo", false);
        HttpResponse<String> response = todoClient.createTodo(newTodo);
        assertEquals(201, response.statusCode());
    }
}