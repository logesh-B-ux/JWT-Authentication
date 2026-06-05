package dev.loki.HelloWorld.services;

import dev.loki.HelloWorld.models.Todo;
import dev.loki.HelloWorld.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createtodo(Todo todo){
       return todoRepository.save(todo);
    }

    public Todo todobyid(Long id){
        return todoRepository.findById(id).orElse(null);
    }

    public List<Todo> alltodo(){
        return todoRepository.findAll();
    }
    public Todo updatetodo(Todo todo){
        return todoRepository.save(todo);
    }
    public void deletetodo(Long id){
        todoRepository.delete(todobyid(id));
    }
}
