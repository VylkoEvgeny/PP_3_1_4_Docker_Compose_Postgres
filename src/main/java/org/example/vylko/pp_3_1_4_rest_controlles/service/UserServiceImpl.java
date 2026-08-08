package org.example.vylko.pp_3_1_4_rest_controlles.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.vylko.pp_3_1_4_rest_controlles.entity.Role;
import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.example.vylko.pp_3_1_4_rest_controlles.repository.RoleRepository;
import org.example.vylko.pp_3_1_4_rest_controlles.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
    }

    @Transactional
    @Override
    public User save(User user, Set<Long> roleId) {
        if (roleId == null) {
            user.setRoles(new HashSet<>());
        } else {
            List<Role> rolesById = roleRepository.findAllById(roleId);
            user.setRoles(new HashSet<>(rolesById));
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        User user = findById(id);
        userRepository.delete(user);
    }

    @Transactional
    @Override
    public User update(User user, Set<Long> roleId) {
        User userForUpdate = userRepository.findById(user.getId())
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + user.getId()));
        userForUpdate.setFirstName(user.getFirstName());
        userForUpdate.setLastName(user.getLastName());
        userForUpdate.setEmail(user.getEmail());
        userForUpdate.setAge(user.getAge());
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            userForUpdate.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        if (roleId != null) {
            List<Role> rolesById = roleRepository.findAllById(roleId);
            userForUpdate.setRoles(new HashSet<>(rolesById));
        } else {
            userForUpdate.setRoles(new HashSet<>());
        }
        return userRepository.save(userForUpdate);
    }


    @Transactional(readOnly = true)
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found with: " + email));
    }
}
