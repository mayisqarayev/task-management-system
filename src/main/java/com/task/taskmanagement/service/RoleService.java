package com.task.taskmanagement.service;

import com.task.taskmanagement.dto.request.CreateRoleRequestDto;
import com.task.taskmanagement.dto.response.RoleResponseDto;
import com.task.taskmanagement.entity.RoleEntity;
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
        RoleEntity entity = new RoleEntity();
        entity.setAuthority(requestDto.getRoleName());
        roleRepository.save(entity);
    }

    public List<RoleResponseDto> getAll() {
        return roleRepository.findAll().stream()
                .map(entity -> new RoleResponseDto(entity.getAuthority()))
                .toList();
    }
}
