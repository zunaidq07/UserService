package org.example.userservice.security.models;

import lombok.NoArgsConstructor;
import org.example.userservice.models.Role;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import tools.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize
@NoArgsConstructor
public class CustomGrantedAuthority implements GrantedAuthority {
    Role role;

    public CustomGrantedAuthority(Role role) {
        this.role = role;
    }
    @Override
    public @Nullable String getAuthority() {
        return role.getName();
    }
}
