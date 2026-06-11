package com.tradeflow.user;

import com.tradeflow.common.BaseEntity;
import jakarta.persistence.*;

@Entity @Table(name = "users")
public class User extends BaseEntity {
    @Column(nullable = false, unique = true) private String username;
    @Column(nullable = false) private String passwordHash;
    @Column(nullable = false) private String name;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private RoleName role;
    @Column(nullable = false) private boolean enabled = true;
    public String getUsername() { return username; } public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; } public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public RoleName getRole() { return role; } public void setRole(RoleName role) { this.role = role; }
    public boolean isEnabled() { return enabled; } public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
