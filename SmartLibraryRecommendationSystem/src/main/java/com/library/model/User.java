package com.library.model;

public class User {

    private int userId;
    private String name;
    private String email;
    private String favoriteGenre;

    public User() {}

    public User(String name, String email, String favoriteGenre) {
        this.name = name;
        this.email = email;
        this.favoriteGenre = favoriteGenre;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getFavoriteGenre() {
        return favoriteGenre;
    }

}