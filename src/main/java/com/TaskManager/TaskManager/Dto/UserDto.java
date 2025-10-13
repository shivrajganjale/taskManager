package com.TaskManager.TaskManager.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    @NotEmpty
    private String firstName;
    @NotEmpty
    private String lastName;
    @NotEmpty(message = "Email Required")
    @Email
    private String email;
//    @NotEmpty(message = "Username Required")
//    private String username;
    @NotEmpty(message = "Password Required")
    private String password;

}
