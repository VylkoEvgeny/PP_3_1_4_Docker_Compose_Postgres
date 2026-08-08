package org.example.vylko.pp_3_1_4_rest_controlles.controllers;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.Role;
import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.service.RoleService;
import org.example.vylko.pp_3_1_4_rest_controlles.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String getAdminPanel(Authentication authentication,
                        Model model) {
        User currentUser = (User) authentication.getPrincipal();
        List<User> userList = userService.findAll();
        model.addAttribute("userList", userList);
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("allRoles", roleService.findAll());
        return "adminPanel";
    }


    @GetMapping("/new")
    public String newUser(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", roleService.findAll());
        return "newUser";
    }

    @PostMapping("/create")
    public String createNewUser(@ModelAttribute User user,
                                @RequestParam(value = "roleId", required = false) Set<Long> roleId) {
        userService.save(user, roleId);
        return "redirect:/admin";
    }

    @GetMapping("/pageForEdit")
    public String getPageForEditUser(Model model, @RequestParam("id") Long id) {
        User user = userService.findById(id);
        List<Role> allRoles = roleService.findAll();
        model.addAttribute("user", user);
        model.addAttribute("allRoles", allRoles);
        return "editUser";
    }

    @PatchMapping("/edit")
    public String editUser(@ModelAttribute User user,
                           @RequestParam(value = "roleId", required = false) Set<Long> roleId) {
        userService.update(user, roleId);
        return "redirect:/admin";
    }

    @DeleteMapping("/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteById(id);
        return "redirect:/admin";
    }
}