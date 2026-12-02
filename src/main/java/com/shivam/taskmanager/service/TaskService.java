package com.shivam.taskmanager.service;

import com.shivam.taskmanager.dto.CreateTaskRequest;
import com.shivam.taskmanager.dto.TaskResponse;
import com.shivam.taskmanager.entity.Task;
import com.shivam.taskmanager.repository.TaskRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){

            this.taskRepository = taskRepository;
    }

    @Transactional
    public TaskResponse createTask(CreateTaskRequest request){

      Task task = new Task(
                request.getTitle(),
                request.getDescription()
        );

        Task savedTask = taskRepository.save(task);

        return new TaskResponse(
            savedTask.getId(),
            savedTask.getTitle(),
            savedTask.getDescription(),
            savedTask.isCompleted()
        );
    }
    
}
