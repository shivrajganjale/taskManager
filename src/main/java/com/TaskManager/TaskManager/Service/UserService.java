package com.TaskManager.TaskManager.Service;

import com.TaskManager.TaskManager.Dto.UserDto;
import com.TaskManager.TaskManager.Entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public interface UserService {


    void saveUser(UserDto userDto);

      User findUserByEmail(String email) ;

       List<UserDto> findAllUsers();

}
