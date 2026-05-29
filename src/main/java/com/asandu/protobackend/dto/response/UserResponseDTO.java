package com.asandu.protobackend.dto.response;

public class UserResponseDTO {

    private Long id;

    private String username;

    private String email;

    private Integer age;

    private String city;

    private String role;

    public UserResponseDTO() {
    }

    public UserResponseDTO(Long id, String username, String email,
                           Integer age, String city, String role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.age = age;
        this.city = city;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public String getRole() {
        return role;
    }
}