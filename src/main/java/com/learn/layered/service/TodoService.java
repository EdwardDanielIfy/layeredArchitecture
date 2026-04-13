package com.learn.layered.service;

import com.learn.layered.dto.CreateToDoResponse;
import com.learn.layered.model.Todo;
import com.learn.layered.dto.CreateToDoRequest;
import com.learn.layered.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public CreateToDoResponse createTodo(CreateToDoRequest request) {

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Todo title cannot be empty");
        }

        Todo todo = new Todo(request.getTitle(), request.getDescription());
        Todo saved = todoRepository.save(todo);


        return toResponse(saved);
    }

    public List<CreateToDoResponse> getAllTodos() {
        return todoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CreateToDoResponse getTodoById(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo with id: " + id + "not found"));
        return toResponse(todo);
    }

    public CreateToDoResponse completeTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo with id: " + id  + "not found"));
        if (todo.isCompleted()) {
            throw new IllegalStateException("Todo is already completed");
        }
        todo.setCompleted(true);
        Todo saved = todoRepository.save(todo);
        return toResponse(saved);
    }

    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("Todo with id: " + id + " not found");
        }
        todoRepository.deleteById(id);
    }


    private CreateToDoResponse toResponse(Todo todo) {
        return new CreateToDoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted()
        );
    }
}
