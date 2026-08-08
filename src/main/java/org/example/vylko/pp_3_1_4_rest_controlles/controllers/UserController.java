package org.example.vylko.pp_3_1_4_rest_controlles.controllers;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    //    @GetMapping
//    public String userPage(Authentication authentication,
//                           Model model) {
//        Object principal = authentication.getPrincipal();
//        User user = (User) principal;
//        model.addAttribute("user", user);
//        return "userPage";
//    }
    @GetMapping
    public String userPage(Authentication authentication, Model model) {
        Object principal = authentication.getPrincipal();
        User user = (User) principal;
        model.addAttribute("user", user);
        return "user";
    }

}
