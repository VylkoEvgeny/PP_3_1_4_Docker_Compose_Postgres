package org.example.vylko.pp_3_1_4_rest_controlles.service;



import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;

import java.util.List;
import java.util.Set;

public interface UserService {
    User findById(Long id);

    User save(User user, Set<Long> roleId);

    void deleteById(Long id);

    User update(User user, Set<Long> roleId);

    List<User> findAll();

    User findByEmail(String email);
}
