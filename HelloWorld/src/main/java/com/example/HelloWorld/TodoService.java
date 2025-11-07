package com.example.HelloWorld;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.HelloWorld.models.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createtodo(Todo todo){
        return todoRepository.save(todo);
    }

    public Todo gettodobyId(Long id){
        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found"));
    }

    public List<Todo> getallTodos(){
        return todoRepository.findAll();
    }

    public Todo updateTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public void deleteTodobyId(Long id){
        todoRepository.delete(gettodobyId(id));
    }

    public void deleteTodo(Todo todo){
         todoRepository.delete(todo);
    }


}
