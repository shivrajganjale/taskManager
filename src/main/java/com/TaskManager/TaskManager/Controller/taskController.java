package com.TaskManager.TaskManager.Controller;

import com.TaskManager.TaskManager.Dto.TaskDto;
import com.TaskManager.TaskManager.Entity.Task;
import com.TaskManager.TaskManager.Service.TaskService;
import lombok.AllArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
@AllArgsConstructor
public class taskController {
   private TaskService taskService;

//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/tasks")
    public String showTasks(Model model){
        List<TaskDto> tasks=taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks/taskList";
    }

//    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/tasks")
    public String saveTask(@ModelAttribute("task") TaskDto taskDto) {
        taskService.createtask(taskDto); // Save to DB
        return "redirect:/tasks?success"; // Redirect to task list after saving
    }




    @GetMapping("/createTask")
    public String showCreateForm(Model model) {
        TaskDto taskDto=new TaskDto();
        model.addAttribute("task",taskDto);
        return "tasks/createTask.html";
    }

//    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTaskById(id);
        return "redirect:/tasks?deleted=true";  //  add query param
    }

//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/tasks/edit/{id}")
    public String editTask(@PathVariable Long id,Model model){
        TaskDto taskDto=taskService.getTaskById(id);
        model.addAttribute("task",taskDto);
        return "tasks/editTask";

    }

//    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PostMapping("/tasks/{id}")
    public String updateTask(@PathVariable Long id,@ModelAttribute("task") TaskDto taskDto){

        taskService.updateTask(id,taskDto);
        return "redirect:/tasks?updated";

    }

    @PostMapping("/tasks/{id}/complete")
    public String markTaskAsCompleted(@PathVariable Long id) {
        taskService.markTaskAsCompleted(id);
        return "redirect:/tasks?completed=true";
    }









}
