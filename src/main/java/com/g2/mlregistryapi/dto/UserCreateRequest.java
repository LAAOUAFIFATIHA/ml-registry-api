package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.Location;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import java.time.LocalDate;

public record UserCreateRequest(
        @Pattern(regexp = "^(mr|miss|dr|)$") String title,
        @NotBlank @Size(min = 2, max = 50) String firstName,
        @NotBlank @Size(min = 2, max = 50) String lastName,
        @NotBlank @Email String email,
        @Size(min = 2, max = 100) String organization,
        LocalDate dateOfBirth,
        String phone,
        @URL String picture,
        @Valid Location location
) {
    @AssertTrue(message = "dateOfBirth doit être entre 1900 et aujourd'hui")
    public boolean isDateOfBirthValid() {
        return dateOfBirth == null ||
                (!dateOfBirth.isBefore(LocalDate.of(1900, 1, 1)) && !dateOfBirth.isAfter(LocalDate.now()));
    }
}