package com.task.taskmanagement.service;

import com.task.taskmanagement.dto.request.CreateRoleRequestDto;
import com.task.taskmanagement.dto.response.RoleResponseDto;
import com.task.taskmanagement.entity.RoleEntity;
import com.task.taskmanagement.exception.role.RoleAlreadyExistsException;
import com.task.taskmanagement.exception.role.RoleNotFoundException;
import com.task.taskmanagement.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void save(CreateRoleRequestDto requestDto) {
        String name = requestDto.getRoleName().trim().toUpperCase();
        if (!name.startsWith("ROLE_")) {
            name = "ROLE_" + name;
        }

        if (roleRepository.existsByAuthority(name)) {
            throw new RoleAlreadyExistsException("Role already exists");
        }

        RoleEntity entity = new RoleEntity();
        entity.setAuthority(requestDto.getRoleName());
        roleRepository.save(entity);
    }

    public List<RoleResponseDto> getAll() {
        return roleRepository.findAll().stream()
                .map(entity -> new RoleResponseDto(entity.getId(), entity.getAuthority()))
                .toList();
    }

    protected RoleEntity getRoleEntityById(Integer id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException("Role not found"));
    }
}
