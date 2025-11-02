package com.freund.entity;

/**
 * Sučelje koje zahtijeva identifikator entiteta.
 * Implementirano od strane {@link User} i {@link Course}.
 */
public sealed interface Identifiable permits User, Course {
    int getId();
    void setId(int id);
}
