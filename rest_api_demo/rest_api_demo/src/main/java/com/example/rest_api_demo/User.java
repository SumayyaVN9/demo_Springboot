package com.example.rest_api_demo;

public class User {
    private Long id;
    private String name;
    private String email;

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public User() {}

    public User(String name, String email) {
        this.name = name;
//        this.id = id;
        this.email = email;
    }


}

