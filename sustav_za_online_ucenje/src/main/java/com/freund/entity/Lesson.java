package com.freund.entity;

/**
 * Klasa koja predstavlja pojedinačno predavanje unutar tečaja.
 */
public class Lesson {
    private int lessonId;
    private Course course;

    /**
     * @param lessonId identifikator lekcije
     * @param course   tečaj kojem lekcija pripada
     */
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
