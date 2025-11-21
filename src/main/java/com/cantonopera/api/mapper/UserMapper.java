package com.cantonopera.api.mapper;

import com.cantonopera.api.dto.UserDTO;
import com.cantonopera.api.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDto(User u) {
        if (u == null) return null;
        return UserDTO.builder()
                .id(u.getId())
                .username(u.getUsername())
                .email(u.getEmail())
                .role(u.getRole() != null ? u.getRole().name() : null)
                .cityId(u.getCity() != null ? u.getCity().getId() : null)
                .cityName(u.getCity() != null ? u.getCity().getName() : null)
                .isActive(u.getIsActive())
                .build();
    }
}
