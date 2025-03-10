package dto;

import domain.User;

public class UserDto {
    private Long userId;
    private String name;
    private String firstName;
    private String email;
    private String contact;
    private String role;

    public UserDto() {
    }
    public UserDto(User user) {
        this.userId = user.getUserId();
        this.name = user.getName();
        this.firstName = user.getFirstName();
        this.email = user.getEmail();
        this.contact = user.getContact();
        this.role = user.getRole();
    }

    public Long getUserId() { return userId; }
    public String getName() { return name; }
    public String getFirstName() { return firstName; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public String getRole() { return role; } 
    // Getters et setters...
    public void setUserId(Long userId) { this.userId = userId; }
    public void setName(String name) { this.name = name; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setEmail(String email) { this.email = email; }
    public void setContact(String contact) { this.contact = contact; }
    public void setRole(String role) { this.role = role; }
}

