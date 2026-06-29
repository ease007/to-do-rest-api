package com.example.todo_api.dto;

import com.example.todo_api.Enum.Priority;
import com.example.todo_api.Enum.Status;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TodoRequestDto {

        @NotBlank(message = "title is required")
        private String title;
        @NotBlank(message = "description is required")
        private String description;
        @NotNull(message = "status is required")
        private Status status;
        @NotNull(message = "priority is required")
        private Priority priority;
        @FutureOrPresent(message = "due date must be in future")
        private LocalDate dueDate;




}
