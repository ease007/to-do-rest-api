package com.example.todo_api.service;

import com.example.todo_api.Enum.Priority;
import com.example.todo_api.Enum.Status;
import com.example.todo_api.dto.TodoRequestDto;
import com.example.todo_api.dto.TodoResponseDto;
import com.example.todo_api.entity.Todo;
import com.example.todo_api.exception.ToDoNotFoundException;
import com.example.todo_api.repo.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.ReactiveSortHandlerMethodArgumentResolver;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepo todoRepo;
//    crud : create, read, update, delete

// create

    public TodoResponseDto createTodo(TodoRequestDto todoRequestDto){
        Todo todo = new Todo();
         todo = todoRequestConvertToTodo(todo,todoRequestDto);
        todoRepo.save(todo);

        return todoToToResponseDto(todo);
    }
//   read by id

  public TodoResponseDto getTodoById(Long id){

      Todo todo = todoRepo.findById(id).orElseThrow(()-> new ToDoNotFoundException("todo not found"));
      return todoToToResponseDto(todo);

  }
//  read all todos
    public List<TodoResponseDto> getTodos(){

       List<Todo> listOfTodos = new ArrayList<>();
       listOfTodos = todoRepo.findAll() ;
       List<TodoResponseDto> listOfResponseTodo = new ArrayList<>();
       for(Todo todo : listOfTodos){
           TodoResponseDto todoResponseDto = todoToToResponseDto(todo);
           listOfResponseTodo.add(todoResponseDto);
       }
       return listOfResponseTodo;
    }

//    update
    public TodoResponseDto updateTodo(Long id,TodoRequestDto todoRequestDto){

        Todo todo = todoRepo.findById(id).orElseThrow(()-> new ToDoNotFoundException("todo not found"));

        todo = todoRequestConvertToTodo(todo,todoRequestDto);
        todoRepo.save(todo);
        return todoToToResponseDto(todo);
    }

//    patch
    public TodoResponseDto patchTodo(Long id,Status status){
        Todo todo = todoRepo.findById(id).orElseThrow(()-> new ToDoNotFoundException("todo not found"));
        todo.setStatus(status);
        todoRepo.save(todo);
        return todoToToResponseDto(todo);
    }

//    delete
    public void deleteTodo(Long id){
        if(!todoRepo.existsById(id))
            throw new ToDoNotFoundException("to do not found");
        else{
            todoRepo.deleteById(id);
        }
    }
// read by status
    public List<TodoResponseDto> getByStatus(Status status){
        List<Todo> todoList = todoRepo.findByStatus(status);
        if(todoList == null) throw new ToDoNotFoundException("todos not found");
        List<TodoResponseDto> list = new ArrayList<>();
        for(Todo todo: todoList)
            list.add(todoToToResponseDto(todo));

        return list;
    }

    public List<TodoResponseDto> getByPriority(Priority priority){
        List<Todo> todoList = todoRepo.findByPriority(priority);
        if(todoList == null) throw new ToDoNotFoundException("todos not found");
        List<TodoResponseDto> list = new ArrayList<>();
        for(Todo todo: todoList)
            list.add(todoToToResponseDto(todo));

        return list;
    }



    public TodoResponseDto todoToToResponseDto(Todo todo){
        TodoResponseDto todoResponseDto = new TodoResponseDto();

        todoResponseDto.setId(todo.getId());
        todoResponseDto.setTitle(todo.getTitle());
        todoResponseDto.setDescription(todo.getDescription());
        todoResponseDto.setStatus(todo.getStatus());
        todoResponseDto.setPriority(todo.getPriority());
        todoResponseDto.setCreatedAt(todo.getCreatedAt());
        todoResponseDto.setDueDate(todo.getDueDate());

        return todoResponseDto;
    }
    public Todo todoRequestConvertToTodo(Todo todo,TodoRequestDto todoRequestDto){

        todo.setTitle(todoRequestDto.getTitle());
        todo.setDescription(todoRequestDto.getDescription());
        todo.setStatus(todoRequestDto.getStatus());
        todo.setPriority(todoRequestDto.getPriority());
        todo.setDueDate(todoRequestDto.getDueDate());

        return todo;
    }





}
