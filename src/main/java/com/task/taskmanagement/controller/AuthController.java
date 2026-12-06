package com.task.taskmanagement.controller;

import ch.qos.logback.core.joran.event.SaxEventRecorder;
import com.task.taskmanagement.dto.request.LoginRequestDto;
import com.task.taskmanagement.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDto requestDto) {
        return service.login(requestDto);
    }
}
