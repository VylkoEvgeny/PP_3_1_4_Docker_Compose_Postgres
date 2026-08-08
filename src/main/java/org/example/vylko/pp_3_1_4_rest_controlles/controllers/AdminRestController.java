package org.example.vylko.pp_3_1_4_rest_controlles.controllers;

import org.example.vylko.pp_3_1_4_rest_controlles.dto.RoleDto;
import org.example.vylko.pp_3_1_4_rest_controlles.dto.UserDto;
import org.example.vylko.pp_3_1_4_rest_controlles.dto.UserRequestDto;
import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.service.RoleServiceImpl;
import org.example.vylko.pp_3_1_4_rest_controlles.service.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminRestController {

    private final UserServiceImpl userService;
    private final RoleServiceImpl roleService;

    public AdminRestController(UserServiceImpl userService, RoleServiceImpl roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/users")
    public List<UserDto> getUsers() {
        return userService.findAll()
                .stream()
                .map(UserDto::new)
                .toList();
    }

    @GetMapping("/users/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return new UserDto(userService.findById(id));
    }

    @GetMapping("/roles")
    public List<RoleDto> getRoles() {
        return roleService.findAll()
                .stream()
                .map(RoleDto::new)
                .toList();
    }

    @PutMapping("/users/{id}")
    public UserDto updateUser(@PathVariable Long id,
                              @RequestBody UserRequestDto userRequestDto) {
        User user = new User();
        user.setId(id);
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setAge(userRequestDto.getAge());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());
        return new UserDto(userService.update(user, userRequestDto.getRoleIds()));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
    }

    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserRequestDto userRequestDto) {

        User user = new User();

        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setAge(userRequestDto.getAge());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());

        return new UserDto(userService.save(user, userRequestDto.getRoleIds()));
    }
}
