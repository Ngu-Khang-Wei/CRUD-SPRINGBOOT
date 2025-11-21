package com.khangwei.rest.webservices.restful_web_services.todo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TodoHardcodedService {
    private static List<Todo> todos = new ArrayList<>();
    private static Long idCounter = (long) 0;

    static {
        todos.add(new Todo(++idCounter, "khangwei", "Learn AWS", new Date(System.currentTimeMillis()), false));
        todos.add(new Todo(++idCounter, "khangwei", "Learn DevOps", new java.sql.Date(System.currentTimeMillis()), false));
        todos.add(new Todo(++idCounter, "khangwei", "Learn Full Stack Development", new java.sql.Date(System.currentTimeMillis()), false));
    }

    public List<Todo> findAll() {
        return todos;
    }

    public Todo save(Todo todo) {
        System.out.println("The initial todo id is " + todo.getId());
        if (todo.getId() == -1 || todo.getId() == 0) {
            todo.setId(++idCounter);
            System.out.println("Now the todo id is " + todo.getId());
            todos.add(todo);
        } else {
            System.out.println("This was executed instead");
            deleteById(todo.getId());
            todos.add(todo);
        }
        return todo;
    }

    public Todo deleteById(Long id) {
        Todo todo = findById(id);

        if (todo == null) {
            return null;
        }

        if (todos.remove(todo)) {
            return todo;
        }

        return null;

    }

    public Todo findById(Long id) {
        for (Todo todo : todos) {
            if (todo.getId() == id) {
                return todo;
            }
        }
        return null;
    }
}
