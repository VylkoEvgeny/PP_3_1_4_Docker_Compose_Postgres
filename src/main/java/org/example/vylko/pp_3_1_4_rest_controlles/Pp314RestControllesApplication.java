package org.example.vylko.pp_3_1_4_rest_controlles;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Set;

@SpringBootApplication
public class Pp314RestControllesApplication {

    public static void main(String[] args) {
        SpringApplication.run(Pp314RestControllesApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserService userService) {
        return args -> {
            User user = new User();

            user.setFirstName("Admin");
            user.setLastName("Admin");
            user.setAge((byte) 30);
            user.setEmail("admin@mail.ru");
            user.setPassword("1234");

            userService.save(user, Set.of(1L));
        };
    }
}
