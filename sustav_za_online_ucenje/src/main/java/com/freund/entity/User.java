package com.freund.entity;

/**
 * Predstavlja korisnika sustava za online učenje.
 * Nasljeđuje {@link Person} i implementira {@link Identifiable}.
 */
public final class User extends Person implements Identifiable {
    private int id;

    /**
     * @param id jedinstveni identifikator
     * @param name ime korisnika
     * @param age dob korisnika
     */
    public User(int id, String name, int age) {
        super(name, age);
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    /** {@inheritDoc} */
    @Override
    public String getRoleDescription() {
        return "Registered User";
    }
    
}
