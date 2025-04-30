package dto;

import domain.User;

public class UserDto {
    private Long userId;
    private String email;
    private String name;
    private String firstName;
    private String role;
    private String token; // Même si vous n'utilisez pas JWT, incluez ce champ

    public UserDto() {}

    public UserDto(User user) {
        this.userId = user.getUserId();
        this.email = user.getEmail();
        this.name = user.getName();
        this.firstName = user.getFirstName();
        this.role = user.getRole();
        // Vous pouvez simplement générer un token basique
        this.token = "token-" + user.getUserId() + "-" + System.currentTimeMillis();
    }

    // Getters and setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}