package com.example.zadankopzdr;

public class User {
    private String firstName;
    private String lastName;
    private int avatar;

    public User(String firstName, String lastName,int avatar) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.avatar = avatar;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public int getAvatar(){
        return avatar;
    }
}
