package dev.loki.HelloWorld.controller;

import dev.loki.HelloWorld.services.TodoService;
import dev.loki.HelloWorld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloWorldController {
    @Autowired
    private TodoService todoService;
    @PostMapping("/create")
    ResponseEntity<Todo> createtodos(@RequestBody Todo todo){
       return new ResponseEntity<>(todoService.createtodo(todo), HttpStatus.OK);
    }
    @GetMapping("/hello")
    String sayHello(){
        return "Hello From Loki";
    }

    @GetMapping("/{id}")
    ResponseEntity<Todo> getbyid(@PathVariable Long id){
        return new ResponseEntity<>(todoService.todobyid(id),HttpStatus.OK);
    }
    @GetMapping("/")
    ResponseEntity<List<Todo>> getall(){
        return new ResponseEntity<>(todoService.alltodo(),HttpStatus.OK);
    }
    @PutMapping("/update")
    ResponseEntity<Todo> updatetodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updatetodo(todo),HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/delete/{id}")
    void deletetodo(@PathVariable Long id){
         todoService.deletetodo(id);
    }
}
