package org.example.vylko.pp_3_1_4_rest_controlles.service;

import org.example.vylko.pp_3_1_4_rest_controlles.entity.Role;
import org.example.vylko.pp_3_1_4_rest_controlles.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }
}
