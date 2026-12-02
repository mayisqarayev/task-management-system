package com.task.taskmanagement.service;

import com.task.taskmanagement.dto.request.AssignRoleRequestDto;
import com.task.taskmanagement.dto.request.ChangeRoleRequestDto;
import com.task.taskmanagement.entity.RoleEntity;
import com.task.taskmanagement.entity.UserEntity;
import com.task.taskmanagement.entity.UserRoleEntity;
import com.task.taskmanagement.exception.UserRoleNotFoundException;
import com.task.taskmanagement.repository.UserRoleRepository;
import org.springframework.stereotype.Service;

@Service
public class UserRoleService {

    private final UserRoleRepository repository;
    private final UserService userService;
    private final RoleService roleService;

    public UserRoleService(UserRoleRepository repository, UserService userService, RoleService roleService) {
        this.repository = repository;
        this.userService = userService;
        this.roleService = roleService;
    }

    public void addRole(AssignRoleRequestDto requestDto) {
        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());
        UserEntity userEntity = userService.getUserEntityById(requestDto.getUserId());

        UserRoleEntity entity = new UserRoleEntity();
        entity.setUser(userEntity);
        entity.setRole(roleEntity);
        repository.save(entity);
    }

    public void changeRole(Integer id, ChangeRoleRequestDto requestDto) {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundException("User role not found"));

        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());
        UserEntity userEntity = userService.getUserEntityById(requestDto.getUserId());

        entity.setRole(roleEntity);
        entity.setUser(userEntity);

        repository.save(entity);
    }

    public void deleteRole(Integer id) {
        repository.deleteById(id);
    }
}
