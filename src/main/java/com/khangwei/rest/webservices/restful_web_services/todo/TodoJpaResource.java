package com.khangwei.rest.webservices.restful_web_services.todo;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TodoJpaResource {

    @Autowired
    private TodoJpaRepository todoJpaRepository;

    public TodoJpaResource(TodoHardcodedService todoService) {
        
    }

    @GetMapping("/jpa/users/{username}/todos")
    public List<Todo> getAllTodos(@PathVariable String username) {
        List<Todo> todos = todoJpaRepository.findByUsername(username);
        System.out.println("What actually happened: " + todos);
        return todos;
    }

     @GetMapping("/jpa/users/{username}/todos/{id}")
    public Todo getTodo(@PathVariable String username, @PathVariable Long id) {
        return todoJpaRepository.findById(id).get();
    }

    @DeleteMapping("/jpa/users/{username}/todos/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable String username, @PathVariable Long id) {
        System.out.println("Repo work: I wanted to delete thsi actually");
        todoJpaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }   

    @PutMapping("/jpa/users/{username}/todos/{id}")
    public ResponseEntity<Todo> updateTodo(
        @PathVariable String username,
        @PathVariable Long id,
        @RequestBody Todo todo
    ) {
        Todo todoUpdated = todoJpaRepository.save(todo);
        return ResponseEntity.ok(todoUpdated);
    }   

    @PostMapping("/jpa/users/{username}/todos")
    public ResponseEntity<Todo> createTodo(
        @PathVariable String username,
        @RequestBody Todo todo
    ) {
        todo.setId(null);
        todo.setUsername(username);
        Todo createdTodo = todoJpaRepository.save(todo);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(createdTodo.getId())
            .toUri();
        return ResponseEntity.created(uri).build();
    }   

    

}
