package com.freund.entity;

public final class Course implements Identifiable, Pricable {
    private int id;
    private String name;
    private int price;

    public Course(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Course(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
    }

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

        public Course build() {
            return new Course(this);
        }

    }

    public static Course getCourse(Course[] courses, String name) {
        for (int i = 0; i < courses.length; i++) {
            if (courses[i].getName().equals(name)) {
                return courses[i];
            }
        }
        return null;
    }

    @Override
    public int getId() {
        return id;
    }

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

    public void setPrice(int price) {
        this.price = price;
    }

}
