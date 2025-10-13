package com.TaskManager.TaskManager.Repository;

import com.TaskManager.TaskManager.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

Role findByName(String name);


}
