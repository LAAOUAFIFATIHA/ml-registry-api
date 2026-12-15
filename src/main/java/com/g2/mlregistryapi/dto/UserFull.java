package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.Location;
import com.g2.mlregistryapi.model.User;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserFull(String id, String title, String firstName, String lastName, String email,
                       String organization, LocalDate dateOfBirth, LocalDateTime registerDate,
                       String phone, String picture, Location location) {

    public static UserFull from(User u) {
        return new UserFull(u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getEmail(),
                u.getOrganization(), u.getDateOfBirth(), u.getRegisterDate(),
                u.getPhone(), u.getPicture(), u.getLocation());
    }
}