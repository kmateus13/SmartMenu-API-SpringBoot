package com.smartmenu.SmartMenu_Api.User;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    @Size(min = 6, message = "Mínimo 6 caracteres")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.role == UserRole.ADMIN) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_WAITER"), new SimpleGrantedAuthority("ROLE_KITCHEN"));
        } else if (this.role == UserRole.KITCHEN) {
            return List.of(new SimpleGrantedAuthority("ROLE_KITCHEN"));
        } else {
            return List.of(new SimpleGrantedAuthority("ROLE_WAITER"));
        }
    }

    @Override
    public String getUsername() {
        return this.username;
    }

}
