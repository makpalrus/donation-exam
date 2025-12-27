package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "t_permissions")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Permission extends BaseEntity implements GrantedAuthority {

    @Column(nullable = false)
    private String permission;

    @Override
    public String getAuthority() {
        return this.permission;
    }
}