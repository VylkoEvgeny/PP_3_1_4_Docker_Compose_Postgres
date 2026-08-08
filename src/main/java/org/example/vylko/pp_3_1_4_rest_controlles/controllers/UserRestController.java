package org.example.vylko.pp_3_1_4_rest_controlles.controllers;

import org.example.vylko.pp_3_1_4_rest_controlles.dto.UserDto;
import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserRestController {
    private final UserService userService;
    public UserRestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/current")
    public UserDto getCurrentUser(Authentication authentication) {
        return new UserDto(userService.findByEmail(authentication.getName()));
    }
}
