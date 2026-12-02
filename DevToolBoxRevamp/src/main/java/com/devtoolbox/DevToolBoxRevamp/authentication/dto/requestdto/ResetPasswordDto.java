package com.devtoolbox.DevToolBoxRevamp.authentication.dto.requestdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResetPasswordDto {
    @NotBlank(message = "email must not be null")
    @Email(message = "must be a valid mail id")
    private String email;
    @NotBlank(message = "Old password is required")
    private String newPassword;
    @NotBlank(message = "New password is required")
    @Size(min = 8, max = 64, message = "New password must be between 8 and 64 characters")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.#^()_+\\-=])[A-Za-z\\d@$!%*?&.#^()_+\\-=]{8,64}$",
            message = "New password must be 8–64 characters and include at least 1 uppercase letter, 1 lowercase letter, 1 digit, and 1 special character"
    )
    private String confirmPassword;
}
