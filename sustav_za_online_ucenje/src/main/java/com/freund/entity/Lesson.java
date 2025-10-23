package com.freund.entity;

public class Lesson {
    private int lessonId;
    private Course course;

    public Lesson(int lessonId, Course course) {
        this.lessonId = lessonId;
        this.course = course;
    }

    public int getLessonId() {
        return lessonId;
    }

    public void setLessonId(int lessonId) {
        this.lessonId = lessonId;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
