package org.example.todo;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TodoClientTest {

    TodoClient todoClient = new TodoClient();

    @Test
    void fetchTodos() throws IOException , InterruptedException {
        List<Todo> todos = todoClient.fetchTodos();
        assertEquals(200,todos.size());
    }
}