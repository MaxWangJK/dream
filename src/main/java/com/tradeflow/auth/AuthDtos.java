package com.tradeflow.auth;
import com.tradeflow.user.RoleName;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
    public record UserSummary(Long id, String username, String name, RoleName role) {}
    public record LoginResponse(String token, UserSummary user) {}
}
