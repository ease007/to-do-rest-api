package com.example.todo_api.exception;
import com.example.todo_api.api.ApiResponse;
import com.example.todo_api.dto.TodoResponseDto;
import com.example.todo_api.entity.Todo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ToDoNotFoundException.class)
    public ResponseEntity<ApiResponse<TodoResponseDto>> apiResponse(ToDoNotFoundException e){
        ApiResponse<TodoResponseDto> apiResponse = new ApiResponse<>(404,"todo not found",null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorMessage);
    }
}




