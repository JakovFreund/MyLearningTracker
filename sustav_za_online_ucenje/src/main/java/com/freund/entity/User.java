package com.freund.entity;

/**
 * Predstavlja korisnika sustava za online učenje.
 * Nasljeđuje {@link Person} i implementira {@link Identifiable}.
 */
public final class User extends Person implements Identifiable {
    private int id;
    private Role role;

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

    public Role getRole(){
        return role;
    }

    public void setRole(Role role){
        this.role = role;
    }

    /** {@inheritDoc} */
    @Override
    public String getRoleDescription() {
        return role.DESCRIPTION;
    }
    
}
