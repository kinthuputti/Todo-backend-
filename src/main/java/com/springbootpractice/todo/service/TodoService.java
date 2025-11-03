package com.springbootpractice.todo.service;

import com.springbootpractice.todo.model.Todo;
import com.springbootpractice.todo.respository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;

    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }
    public Todo addTodo(Todo todo){
        return todoRepository.save(todo);
    }
    public Todo getTodoById(int id){
        return todoRepository.findById(id).orElse(null);

    }
    public Todo update(int id,Todo updatedTodo){
        Todo existingTodo= getTodoById(id);
        if (existingTodo == null) {
            return null;
        }
        existingTodo.setTitle(updatedTodo.getTitle());
        existingTodo.setCompleted(updatedTodo.isCompleted());

        return todoRepository.save(existingTodo);
    }
    public void deleteTodo(int id){
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        }
    }



}
