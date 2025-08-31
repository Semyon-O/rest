package ru.netology.rest.models;

import java.util.ArrayList;

public class User {

    private String name;
    private String password;
    private ArrayList<Authorities> authorities = null;

    public User(String name, String password, ArrayList<Authorities> authorities) {
        this.name = name;
        this.password = password;
        this.authorities = authorities;
    }

    public User(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<Authorities> getAuthorities() {
        return authorities;
    }
}
