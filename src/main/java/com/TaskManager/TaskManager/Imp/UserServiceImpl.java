package com.TaskManager.TaskManager.Imp;

import com.TaskManager.TaskManager.Dto.UserDto;
import com.TaskManager.TaskManager.Entity.Role;
import com.TaskManager.TaskManager.Entity.User;
import com.TaskManager.TaskManager.Repository.RoleRepository;
import com.TaskManager.TaskManager.Repository.UserRepository;
import com.TaskManager.TaskManager.Service.UserService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection for all dependencies
    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void saveUser(UserDto userDto) {
        User user = new User();
        // Combine first name and last name
        user.setName(userDto.getFirstName() + " " + userDto.getLastName());
        user.setEmail(userDto.getEmail());

        // Encrypt password automatically
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // Assign ROLE_USER by default
        Role role = roleRepository.findByName("ROLE_USER");
        if (role == null) {
            role = createDefaultRole();
        }
        user.setRoles(Arrays.asList(role));

        userRepository.save(user);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public List<UserDto> findAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserDto)
                .collect(Collectors.toList());
    }

    // Helper to map User entity to UserDto
    private UserDto mapToUserDto(User user) {
        UserDto userDto = new UserDto();
        String[] nameParts = user.getName().split(" ", 2);
        userDto.setFirstName(nameParts[0]);
        userDto.setLastName(nameParts.length > 1 ? nameParts[1] : "");
        userDto.setEmail(user.getEmail());
        return userDto;
    }

    // Helper to create default role if it doesn't exist
    private Role createDefaultRole() {
        Role role = new Role();
        role.setName("ROLE_USER");
        return roleRepository.save(role);
    }
}
