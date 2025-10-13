package com.TaskManager.TaskManager.Service;

import com.TaskManager.TaskManager.Dto.TaskDto;

import java.util.List;

public interface TaskService {
    List<TaskDto> getAllTasks();
    void createtask(TaskDto taskDto);
    TaskDto getTaskById(Long id);
    void updateTask(Long id,TaskDto taskDto);

    void deleteTaskById(Long id);

    void markTaskAsCompleted(Long id);

}
