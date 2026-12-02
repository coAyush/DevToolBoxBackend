package com.devtoolbox.DevToolBoxRevamp.authentication.dto.requestdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ForgotPasswordDto {
    @NotBlank(message = "must not be null")
    @Email(message = "must be valid mail")
    String email;
}
