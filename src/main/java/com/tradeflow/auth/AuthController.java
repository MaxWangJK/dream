package com.tradeflow.auth;

import com.tradeflow.common.*;
import com.tradeflow.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import static com.tradeflow.auth.AuthDtos.*;

@RestController @RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserRepository users; private final PasswordEncoder passwordEncoder; private final JwtService jwtService;
    public AuthController(UserRepository users, PasswordEncoder passwordEncoder, JwtService jwtService) { this.users = users; this.passwordEncoder = passwordEncoder; this.jwtService = jwtService; }
    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        var user = users.findByUsernameAndDeletedFalse(request.username()).filter(u -> u.isEnabled() && passwordEncoder.matches(request.password(), u.getPasswordHash())).orElseThrow(() -> new BusinessException("Invalid username or password"));
        return ApiResponse.ok(new LoginResponse(jwtService.generate(user.getId(), user.getUsername(), user.getRole().name()), new UserSummary(user.getId(), user.getUsername(), user.getName(), user.getRole())));
    }
}
