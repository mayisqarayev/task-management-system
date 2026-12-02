package com.task.taskmanagement.controller;

import com.task.taskmanagement.dto.request.AddUserRequestDto;
import com.task.taskmanagement.dto.response.AllUserResponseDto;
import com.task.taskmanagement.dto.request.ChangePasswordRequestDto;
import com.task.taskmanagement.dto.request.UpdateUserRequestDto;
import com.task.taskmanagement.dto.response.PageResponseDto;
import com.task.taskmanagement.dto.response.UserResponseDto;
import com.task.taskmanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void saveUser(@RequestBody @Valid AddUserRequestDto requestDto) {
        service.saveUser(requestDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public void updateUser(
           @PathVariable Integer id,
           @RequestBody @Valid UpdateUserRequestDto requestDto
    ) {
        service.updateUser(id, requestDto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public PageResponseDto<AllUserResponseDto> getAll(
            @RequestParam(defaultValue = "0")  int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize
    ) {
        return service.getAll(pageNumber, pageSize);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable Integer id) {
        service.deleteUserById(id);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void activateUserById(@PathVariable Integer id) {
        service.activateUserById(id);
    }

    @PatchMapping("/password/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public void changePassword(
            @PathVariable Integer id,
            @RequestBody @Valid ChangePasswordRequestDto requestDto
    ) {
        service.changePassword(id, requestDto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public UserResponseDto getUserById(@PathVariable Integer id) {
        return service.getUserById(id);
    }
}
