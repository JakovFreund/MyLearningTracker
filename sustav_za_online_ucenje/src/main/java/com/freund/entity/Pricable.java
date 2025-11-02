package com.freund.entity;

/**
 * Sučelje koje zahtijeva implementaciju metode za dohvat cijene.
 * Koristi se za entitete koji imaju monetarnu vrijednost.
 */
public interface Pricable {
    int getPrice();
    void setPrice(int price);
}
