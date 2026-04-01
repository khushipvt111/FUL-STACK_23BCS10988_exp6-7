package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final SequenceGeneratorService sequenceGenerator;

    public TodoService(TodoRepository todoRepository, SequenceGeneratorService sequenceGenerator) {
        this.todoRepository = todoRepository;
        this.sequenceGenerator = sequenceGenerator;
    }

    public Todo createTodo(Todo todo) {
        todo.setId(sequenceGenerator.getNextSequence("todos_seq"));
        return todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() { return todoRepository.findAll(); }

    public Optional<Todo> getTodoById(Integer id) { return todoRepository.findById(id); }

    public Todo updateTodo(Integer id, Todo updatedTodo) {
        return todoRepository.findById(id).map(todo -> {
            todo.setTitle(updatedTodo.getTitle());
            todo.setStatus(updatedTodo.isStatus());
            return todoRepository.save(todo);
        }).orElseThrow(() -> new RuntimeException("Todo not found"));
    }

    public void deleteTodo(Integer id) { todoRepository.deleteById(id); }
}