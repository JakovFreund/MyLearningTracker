package com.freund.entity;

public sealed interface Identifiable permits User, Course {
    int getId();
}
