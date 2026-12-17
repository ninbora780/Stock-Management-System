package org.istad.stockms.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank
        @Size(min = 3, max = 30)
        String name,

        @NotBlank
        @Size(min = 3, max = 30)
        String gender,

        @Email
        String email,

        @NotBlank
        @Size(min = 12, max = 30)
        String password
){
}
