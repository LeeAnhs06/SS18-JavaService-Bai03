package com.ex03.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank
    private String phone;

    @NotBlank
    private String password;

    @Email
    @NotBlank
    private String email;

    /**
     * CUSTOMER, STAFF, ADMIN hoặc dạng có tiền tố ROLE_.
     */
    private String role;
}
