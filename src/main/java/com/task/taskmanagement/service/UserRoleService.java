package com.task.taskmanagement.service;

import com.task.taskmanagement.dto.request.AssignRoleRequestDto;
import com.task.taskmanagement.dto.request.ChangeRoleRequestDto;
import com.task.taskmanagement.entity.RoleEntity;
import com.task.taskmanagement.entity.UserEntity;
import com.task.taskmanagement.entity.UserRoleEntity;
import com.task.taskmanagement.exception.user_role.UserRoleAlreadyExistsException;
import com.task.taskmanagement.exception.user_role.UserRoleNotFoundException;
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

        if (repository.existsByUser_IdAndRole_Id(userEntity.getId(), roleEntity.getId())) {
            throw new UserRoleAlreadyExistsException("User already has this role");
        }

        UserRoleEntity entity = new UserRoleEntity();
        entity.setUser(userEntity);
        entity.setRole(roleEntity);
        repository.save(entity);
    }

    public void changeRole(Integer id, ChangeRoleRequestDto requestDto) {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundException("User role not found"));

        RoleEntity roleEntity = roleService.getRoleEntityById(requestDto.getRoleId());

        if (repository.existsByUser_IdAndRole_Id(entity.getUser().getId(), roleEntity.getId())) {
            throw new UserRoleAlreadyExistsException("User already has this role");
        }

        entity.setRole(roleEntity);
        repository.save(entity);
    }

    public void deleteRole(Integer id) {
        UserRoleEntity entity = repository.findById(id)
                .orElseThrow(() -> new UserRoleNotFoundException("User role not found"));

        repository.delete(entity);
    }
}
