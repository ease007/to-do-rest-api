package com.example.todo_api.dto;


import com.example.todo_api.Enum.Status;
import jakarta.validation.constraints.NotBlank;

public class UpdateDTO {
    @NotBlank(message = "status is required")
    private Status status;
    public void setStatus(Status status){
        this.status=status;
    }
    public Status getStatus() {
        return this.status;
    }

}
