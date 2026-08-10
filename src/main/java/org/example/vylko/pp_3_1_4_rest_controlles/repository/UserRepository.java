package org.example.vylko.pp_3_1_4_rest_controlles.repository;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("""
            SELECT u
            FROM User u
            left join fetch u.roles
            where u.email = :email
            """)
    Optional<User> findByEmail(@Param("email") String email);

    boolean existsByEmail(String email);
}
