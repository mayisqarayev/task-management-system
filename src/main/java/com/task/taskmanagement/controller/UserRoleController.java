package com.task.taskmanagement.controller;

import com.task.taskmanagement.dto.request.AssignRoleRequestDto;
import com.task.taskmanagement.dto.request.ChangeRoleRequestDto;
import com.task.taskmanagement.entity.RoleEntity;
import com.task.taskmanagement.entity.UserEntity;
import com.task.taskmanagement.entity.UserRoleEntity;
import com.task.taskmanagement.exception.UserRoleNotFoundException;
import com.task.taskmanagement.service.UserRoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    private final UserRoleService service;

    public UserRoleController(UserRoleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void addRole(@RequestBody @Valid AssignRoleRequestDto requestDto) {
        service.addRole(requestDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void changeRole(
            @PathVariable Integer id,
            @RequestBody @Valid ChangeRoleRequestDto requestDto) {
        service.changeRole(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void deleteRole(@PathVariable Integer id) {
        service.deleteRole(id);
    }
}
