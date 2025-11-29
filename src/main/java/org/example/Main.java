package org.example;

import org.example.todo.TodoClient;

public class Main {
    public static void main(String[] args) {
        TodoClient todoClient = new TodoClient();
        try {
            var todos = todoClient.fetchTodos();
            todos.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}