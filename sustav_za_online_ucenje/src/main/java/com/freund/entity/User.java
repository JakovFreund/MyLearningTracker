package com.freund.entity;

public final class User extends Person implements Identifiable {
    private int id;

    public User(int id, String name, int age) {
        super(name, age);
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String getRoleDescription() {
        return "Registered User";
    }
    
}
