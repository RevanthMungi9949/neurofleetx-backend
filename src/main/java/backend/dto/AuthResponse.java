package backend.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String role;
    private String name;
    private String email;

    public AuthResponse(String token, String role,
                        String name, String email) {
        this.token = token;
        this.role = role;
        this.name = name;
        this.email = email;
    }
}