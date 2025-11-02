package com.freund.entity;

/**
 * Record koji čuva informaciju o napretku korisnika na određenom tečaju.
 *
 * @param user               korisnik
 * @param course             tečaj
 * @param completionPercent  postotak završenosti tečaja
 */
public record ProgressRecord(User user, Course course, int completionPercent) {

}
