package com.springbootpractice.todo.controller;

import com.springbootpractice.todo.model.Todo;
import com.springbootpractice.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;
    @GetMapping
    public List<Todo> getAllTodos(){
        return todoService.getAllTodos();
    }
    @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable int id){
        return todoService.getTodoById(id);
    }
    @PostMapping
    public Todo addTodo(@RequestBody Todo todo){
        return todoService.addTodo(todo);
    }
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable int id,@RequestBody Todo todo){
        return todoService.update(id,todo);
    }
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable int id){
        todoService.deleteTodo(id);
    }
}
