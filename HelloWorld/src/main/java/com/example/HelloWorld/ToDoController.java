package com.example.HelloWorld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.HelloWorld.models.Todo;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class ToDoController {
//    @PostMapping("")
//    String getTodo
    @Autowired
    private TodoService todoService;
    @GetMapping("/{id}")
    ResponseEntity<Todo>  getTodoById(@PathVariable long id){
        try{
            Todo createdTodo=todoService.gettodobyId(id);
            return new ResponseEntity<>(createdTodo,HttpStatus.OK);
        }catch(RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("/todos")
    ResponseEntity<List<Todo>> getTodos(){
        return new ResponseEntity<List<Todo>>(todoService.getallTodos(),HttpStatus.OK);
    }

    @GetMapping("")
    String getTodoByIdParam(@RequestParam("todoId") long id){
        return "Todo with Id "+ id;
    }

    @PostMapping("/create")
    ResponseEntity<Todo> createuser(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createtodo(todo), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteTodoid(@PathVariable Long id){
        todoService.deleteTodobyId(id);
    }

//    @DeleteMapping("todos")
//    void deletetodo(Todo todo){
//        todoService.deleteTodo(todo);
//    }
}
