package com.project.battleArena.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class LoginRequestDTO {
    @NotNull
    String email;

    @NotNull
    String password;
}p