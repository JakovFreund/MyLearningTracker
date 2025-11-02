package com.freund.entity;

/**
 * Klasa koja povezuje korisnika i tečaj.
 * Predstavlja prijavu korisnika na određeni tečaj.
 */
public class Enrollment {
    private User user;
    private Course course;

    /**
     * @param user   korisnik koji je prijavljen
     * @param course tečaj na koji je prijavljen
     */
    public Enrollment(User user, Course course) {
        this.user = user;
        this.course = course;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

}
