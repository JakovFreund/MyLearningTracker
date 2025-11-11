package com.freund.entity;

public enum Role {
    STUDENT("Student"),
    TEACHER("Teacher"),
    ADMIN("Admin");

    final String DESCRIPTION;

    Role(String description){
        this.DESCRIPTION = description;
    }
}

