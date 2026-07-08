package com.demo.todo;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class TodoService {
    
    private final TodoRepository todoRepository;
    
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    public Todo createTodo(Todo todo) {
        Objects.requireNonNull(todo, "todo must not be null");
        return todoRepository.save(todo);
    }
    
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }
    
    public Optional<Todo> getTodoById(Long id) {
        Objects.requireNonNull(id, "id must not be null");
        return todoRepository.findById(id);
    }
    
    public List<Todo> getTodosByStatus(Boolean completed) {
        Objects.requireNonNull(completed, "completed must not be null");
        return todoRepository.findByCompleted(completed);
    }
    
    public List<Todo> searchTodos(String keyword) {
        Objects.requireNonNull(keyword, "keyword must not be null");
        return todoRepository.findByTitleContainingIgnoreCase(keyword);
    }
    
    public Todo updateTodo(Long id, Todo todoDetails) {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(todoDetails, "todoDetails must not be null");
        Todo existingTodo = todoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        
        existingTodo.setTitle(todoDetails.getTitle());
        existingTodo.setDescription(todoDetails.getDescription());
        existingTodo.setCompleted(todoDetails.getCompleted());
        
        return todoRepository.save(existingTodo);
    }
    
    public void deleteTodo(Long id) {
        Objects.requireNonNull(id, "id must not be null");
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }
    
    public void deleteAllTodos() {
        todoRepository.deleteAll();
    }
}