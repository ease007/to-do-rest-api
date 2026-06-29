package com.example.todo_api.api;

import com.example.todo_api.Enum.Priority;
import com.example.todo_api.Enum.Status;
import com.example.todo_api.dto.TodoRequestDto;
import com.example.todo_api.dto.TodoResponseDto;
import com.example.todo_api.dto.UpdateDTO;
import com.example.todo_api.service.TodoService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<TodoResponseDto>> create(@Valid @RequestBody TodoRequestDto todoRequestDto){
        System.out.println(todoRequestDto.getTitle()+" >>> " +
                "");
        TodoResponseDto todoResponseDto = todoService.createTodo(todoRequestDto);
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(201,"todo created successfully",todoResponseDto);
        log.info("todo created success fully");
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
    @GetMapping("/get{id}")
    public ResponseEntity<ApiResponse<TodoResponseDto>> read(@PathVariable Long id){
        TodoResponseDto todoResponseDto = todoService.getTodoById(id);
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(200,"todo fetched successfully",todoResponseDto);
        log.info("todo read success fully");
        return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<TodoResponseDto>>> readAll(){
       List<TodoResponseDto> todoList = todoService.getTodos();
        ApiResponse<List<TodoResponseDto>>apiResponse = new ApiResponse<>(200,"todos fetched successfully",todoList);
        log.info("todo fetched all success fully");
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update{id}")
    public ResponseEntity<ApiResponse<TodoResponseDto>> update(@PathVariable Long id , @Valid @RequestBody TodoRequestDto todoRequestDto){
        TodoResponseDto todoResponseDto = todoService.updateTodo(id,todoRequestDto);
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(200,"todo updated successfully",todoResponseDto);
        log.info("todo updated success fully");
        return ResponseEntity.ok(apiResponse);

    }
    @PatchMapping("/patch/{id}")
    public ResponseEntity<ApiResponse<TodoResponseDto>> patch(@PathVariable Long id ,   @RequestBody UpdateDTO status){
        TodoResponseDto todoResponseDto = todoService.patchTodo(id,status.getStatus());
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(200,"todo updated successfully",todoResponseDto);
        log.info("todo patched success fully");
        return ResponseEntity.ok(apiResponse);

    }


    @DeleteMapping("/delete{id}")
    public ResponseEntity<ApiResponse<TodoResponseDto>> delete(@PathVariable Long id){
        todoService.deleteTodo(id);
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(204,"todo deleted success fully",null);
        log.info("todo deleted success fully");
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(apiResponse);
    }

    @GetMapping("/getByStatus")
    public ResponseEntity<ApiResponse<List<TodoResponseDto>>> readAllByStatus( @RequestParam Status status){
        List<TodoResponseDto> todoList = todoService.getByStatus(status);
        ApiResponse<List<TodoResponseDto>>apiResponse = new ApiResponse<>(200,"todos fetched by status successfully",todoList);
        log.info("todo fetched by status  success fully");
        return ResponseEntity.ok(apiResponse);
    }
    @GetMapping("/getByPriority")
    public ResponseEntity<ApiResponse<List<TodoResponseDto>>> readAllByPriority( @RequestParam Priority priority){
        List<TodoResponseDto> todoList = todoService.getByPriority(priority);
        ApiResponse<List<TodoResponseDto>>apiResponse = new ApiResponse<>(200,"todos fetched by status successfully",todoList);
        log.info("todo fetched by priority success fully");
        return ResponseEntity.ok(apiResponse);
    }




}
