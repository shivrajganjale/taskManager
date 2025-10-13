package com.TaskManager.TaskManager.Imp;

import com.TaskManager.TaskManager.Dto.TaskDto;
import com.TaskManager.TaskManager.Entity.Task;
import com.TaskManager.TaskManager.Repository.TaskRepo;
import com.TaskManager.TaskManager.Service.TaskService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TaskServiceImp implements TaskService {

    private ModelMapper modelMapper;
    private TaskRepo taskRepo;




    @Override
    public List<TaskDto> getAllTasks() {
        List<Task> tasks=taskRepo.findAll();
        return tasks.stream().map((task) -> modelMapper.map(task,TaskDto.class)).collect(Collectors.toList()) ;
    }

    @Override
    public void createtask(TaskDto taskDto) {
        Task task=modelMapper.map(taskDto,Task.class);
        taskRepo.save(task);

    }

    @Override
    public TaskDto getTaskById(Long id) {
        Task task=taskRepo.findById(id).get();
        TaskDto taskDto=modelMapper.map(task,TaskDto.class);
        return taskDto;

    }

    @Override
    public void updateTask(Long id, TaskDto taskDto) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task ID: " + id));

        task.setName(taskDto.getName());
        task.setDescription(taskDto.getDescription());
        taskRepo.save(task);
    }


    @Override
    public void deleteTaskById(Long id) {
        taskRepo.deleteById(id);
    }

    @Override
    public void markTaskAsCompleted(Long id) {
        Task task = taskRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task ID: " + id));
        task.setCompleted(true);
        taskRepo.save(task);
    }

}




