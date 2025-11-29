package org.example;

import org.example.todo.TodoClient;

public class Main {
    public static void main(String[] args) {
        TodoClient todoClient = new TodoClient();
        try {
            var todos = todoClient.fetchTodos();
            System.out.println("All Todos:");
            todos.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            var firstTodo = todoClient.getTodoById(0);
            System.out.println("First Todo: " + firstTodo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}