package org.example.vylko.pp_3_1_4_rest_controlles.repository;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
