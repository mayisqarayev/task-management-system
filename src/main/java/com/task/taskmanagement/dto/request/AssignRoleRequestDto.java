package com.task.taskmanagement.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssignRoleRequestDto {

    @NotNull(message = "User id can not be null")
    Integer userId;
    @NotNull(message = "Role id can not be null")
    Integer roleId;
}
