package com.TaskManager.TaskManager.Controller;

import com.TaskManager.TaskManager.Dto.UserDto;
import com.TaskManager.TaskManager.Entity.User;
import com.TaskManager.TaskManager.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AuthController {

    private UserService userService;


    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String userRegistrationForm(Model model){
        UserDto user=new UserDto();
        model.addAttribute("user",user);
        return "users/register";
    }

    @GetMapping("/login")
    public String userLoginForm(Model model){
        User user=new User();
        model.addAttribute("user",user);
        return "users/login";
    }

    @PostMapping("/register/save")
    public String registration(@Valid @ModelAttribute("user") UserDto userDto, BindingResult result,Model model){
        //If Duplicate
        User existingUser=userService.findUserByEmail(userDto.getEmail());
        if(existingUser!=null && existingUser.getEmail()!=null && !existingUser.getEmail().isEmpty()){
            result.rejectValue("email",null,"ALready Exists");
        }

        //Form Validation
        if(result.hasErrors()){
            model.addAttribute("user",userDto);
            return "users/register";
        }
        userService.saveUser(userDto);
        return "redirect:/register?success";
    }

    @PostMapping("/authenticate")
    public String authenticateUser(){
        return "";
    }

    @GetMapping("/users")
    public String showAllUsers(Model model){
       List<UserDto> users= userService.findAllUsers();
       model.addAttribute("users",users);
       return "users/user_list";

    }
}
