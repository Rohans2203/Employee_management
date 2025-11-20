package com.ems.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private String role;
    private Integer age;
    private Integer managerId;
    private String avatar;

    public User() {}

    public User(int id, String name, String email, String role, Integer age, Integer managerId, String avatar) {
        this.id = id; this.name = name; this.email = email; this.role = role; this.age = age; this.managerId = managerId; this.avatar = avatar;
    }

    // getters and setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Integer getManagerId() { return managerId; }
    public void setManagerId(Integer managerId) { this.managerId = managerId; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}
