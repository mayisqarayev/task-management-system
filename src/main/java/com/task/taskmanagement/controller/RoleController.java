package com.task.taskmanagement.controller;

import com.task.taskmanagement.dto.request.CreateRoleRequestDto;
import com.task.taskmanagement.dto.response.RoleResponseDto;
import com.task.taskmanagement.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void save(@RequestBody @Valid CreateRoleRequestDto requestDto) {
        roleService.save(requestDto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<RoleResponseDto> getAll() {
        return roleService.getAll();
    }
}
