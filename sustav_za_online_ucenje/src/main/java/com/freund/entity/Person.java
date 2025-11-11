package com.freund.entity;

import java.util.Comparator;
import java.util.List;

/**
 * Apstraktna klasa koja predstavlja osnovni entitet osobe u sustavu za online učenje.
 * Sadrži zajednička svojstva i metode za sve tipove osoba (npr. korisnike, administratore).
 */
public abstract class Person {
    private String name;
    private int age;

    /**
     * @param name ime osobe
     * @param age  dob osobe
     */
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Metoda koja vraća opis uloge osobe.
     *
     * @return opis uloge
     */
    public abstract String getRoleDescription();

    /**
     * Dohvaća osobu prema imenu iz danog niza osoba.
     *
     * @param people niz osoba
     * @param name   ime koje se traži
     * @return objekt {@link Person} s traženim imenom ili null ako ne postoji
     */
    public static Person getPerson(Person[] people, String name) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getName().equals(name)) {
                return people[i];
            }
        }
        return null;
    }

    /**
     * Vraća najmlađu osobu iz danog niza.
     *
     * @param people niz osoba
     * @return najmlađa osoba
     */
    public static Person getYoungestPerson(List<Person> people) {
        Person youngest = people.get(0);
        for (Person person : people) {
            if (person.getAge() < youngest.getAge())
                youngest = person;
        }
        return youngest;
    }

    public static void sortByAge(List<Person> people) {
        people.sort(Comparator.comparingInt(Person::getAge));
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
}