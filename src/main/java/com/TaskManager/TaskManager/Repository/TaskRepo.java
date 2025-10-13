package com.TaskManager.TaskManager.Repository;

import com.TaskManager.TaskManager.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepo extends JpaRepository<Task,Long> {
}
