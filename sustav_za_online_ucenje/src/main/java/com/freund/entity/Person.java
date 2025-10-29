package com.freund.entity;

public abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract String getRoleDescription();

    public static Person getPerson(Person[] people, String name) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getName().equals(name)) {
                return people[i];
            }
        }
        return null;
    }

    public static Person getYoungestPerson(Person[] people) {
        Person youngest = people[0];
        for (Person u : people) {
            if (u.getAge() < youngest.getAge())
                youngest = u;
        }
        return youngest;
    }
}