package com.freund.entity;

public class Course {
    private int courseId;
    private String name;
    private int price;

    public Course(int courseId, String name, int price) {
        this.courseId = courseId;
        this.name = name;
        this.price = price;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
