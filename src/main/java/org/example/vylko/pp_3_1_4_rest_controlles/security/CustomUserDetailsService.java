package org.example.vylko.pp_3_1_4_rest_controlles.security;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        Optional<User> userEntity = userRepository.findByEmail(username);
        return userEntity.orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username
        ));
    }
}
