package com.example.todo_api.repo;

import com.example.todo_api.Enum.Priority;
import com.example.todo_api.Enum.Status;
import com.example.todo_api.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepo extends JpaRepository<Todo,Long> {
    List<Todo> findByStatus(Status status);
    List<Todo> findByPriority(Priority priority);
}
