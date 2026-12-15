package com.g2.mlregistryapi.dto;

import com.g2.mlregistryapi.model.User;

public record UserPreview(String id, String title, String firstName, String lastName, String picture) {

    public static UserPreview from(User u) {
        return new UserPreview(u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getPicture());
    }
}