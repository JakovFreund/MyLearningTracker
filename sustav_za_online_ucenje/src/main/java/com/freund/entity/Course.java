package com.freund.entity;

import java.util.List;
import java.util.Optional;

/**
 * Predstavlja tečaj u sustavu.
 * Implementira sučelja {@link Identifiable} i {@link Pricable}.
 * Podržava Builder obrazac.
 */
public final class Course implements Identifiable, Pricable {
    private int id;
    private String name;
    private int price;

    /**
     * @param id    identifikator tečaja
     * @param name  naziv tečaja
     * @param price cijena tečaja
     */
    public Course(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /**
     * @param builder Builder tečaja
     */
    public Course(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
    }

    /**
     * Implementacija Builder obrasca za klasu {@link Course}.
     */
    public static class Builder {
        private int id;
        private String name;
        private int price;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder price(int price) {
            this.price = price;
            return this;
        }

        /**
         * Kreira novi objekt {@link Course} na temelju podataka graditelja.
         *
         * @return instanca klase {@link Course}
         */
        public Course build() {
            return new Course(this);
        }

    }

    /**
     * Vraća tečaj prema nazivu iz zadanog niza tečaja.
     *
     * @param courses niz tečaja
     * @param name    naziv tečaja koji se traži
     * @return tečaj s odgovarajućim nazivom ili null ako ne postoji
     */
    public static Optional<Course> getCourse(List<Course> courses, String name) {
        return courses.stream()
                      .filter(c -> c.getName().equals(name))
                      .findFirst();
    }

    public static void sortByPrice(List<Course> courses) {
        courses.sort((c1, c2) -> Integer.compare(c2.getPrice(), c1.getPrice()));
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public void setPrice(int price) {
        this.price = price;
    }

}
