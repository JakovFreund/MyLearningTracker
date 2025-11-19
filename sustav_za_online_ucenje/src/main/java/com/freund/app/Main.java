/*
##### Sustav za online učenje - zadatak 50
Aplikacija omogućuje upravljanje entitetima i operacijama specifičnim za područje "Sustav za online učenje". 
Entiteti (npr. User, Booking, Record, Item) moraju biti u paketu `entity`, dok se glavna klasa nalazi u paketu `app`. 
Treba definirati apstraktnu klasu (npr. Person) i sučelja (npr. Reservable, Schedulable) prema potrebi domene. 
Jedan od entiteta mora koristiti builder pattern za konstrukciju objekata.

Potrebno je implementirati označene i neoznačene iznimke koje se logiraju korištenjem Logback biblioteke. 
Kolekcije List, Set i Map koriste se za spremanje podataka, a lambda izrazi za filtriranje i sortiranje entiteta.

Generičke klase, npr. EntityCollection\<T\> i Relation \<A,B\>, moraju biti implementirane. 
Podaci za prijavu (korisničko ime i hashirana lozinka) čitaju se iz tekstualne datoteke, dok se promjene entiteta serijaliziraju u binarne datoteke.

JavaFX ekrani moraju omogućiti prijavu korisnika (barem dvije uloge), upravljanje entitetima kroz TableView (CRUD operacije uz potvrdu izmjena i brisanja) 
te prikaz povijesti promjena učitanih iz binarne datoteke.

Baza podataka mora sadržavati tablice povezane s entitetima aplikacije te klasu za konekciju, izvršavanje upita i zatvaranje konekcije. 
Niti se koriste za paralelne procese (npr. istovremeno osvježavanje podataka i spremanje promjena), uz sinkronizaciju dijeljenih resursa.

Sve klase moraju biti kraće od 200 linija koda, bez SonarQube problema i s Javadoc dokumentacijom.
*/

package com.freund.app;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.freund.entity.Course;
import com.freund.entity.Enrollment;
import com.freund.entity.Person;
import com.freund.entity.User;
import com.freund.exception.InvalidInputException;
import com.freund.exception.NegativeValueException;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        List<Person> people = new ArrayList<Person>();
        List<Course> courses = new ArrayList<Course>();
        List<Enrollment> enrollments = new ArrayList<Enrollment>();

        people.add(new User(0, "Marko", 18));
        people.add(new User(1, "Ivana", 20));
        people.add(new User(2, "Marija", 32));
        people.add(new User(3, "Luka", 24));
        people.add(new User(4, "Matej", 30));

        courses.add(new Course.Builder().id(0).name("Matematika").price(150).build());
        courses.add(new Course(1, "Hrvatski", 250));
        courses.add(new Course(2, "Engleski", 200));
        courses.add(new Course(3, "Njemački", 100));
        courses.add(new Course(4, "Francuski", 300));

        boolean inputRequired = false;

        if (inputRequired) {
            Scanner sc = new Scanner(System.in);
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.print("Unesi ime korisnika: ");
                    String name = sc.nextLine();

                    int age;
                    try {
                        System.out.print("Unesi dob: ");
                        age = Integer.parseInt(sc.nextLine());

                    } catch (NumberFormatException e) {
                        logger.warn("Neispravan unos: očekivan broj, dobiven tekst");
                        throw new InvalidInputException("Unesena vrijednost nije broj");
                    }

                    if (age < 0) {
                        logger.error("Negativna dob unesena: {}", age);
                        throw new NegativeValueException("Dob ne može biti negativna", age);
                    }
                    people.add(new User(i, name, age));
                }
            } catch (InvalidInputException e) {
                logger.error("Greška unosa: {}", e.getMessage());
            } catch (NegativeValueException e) {
                logger.error("Logička greška: {}", e.getMessage());
            } finally {
                sc.close();
            }
        }

        enrollments.add(new Enrollment((User) people.get(0), Course.getCourse(courses, "Matematika").get()));
        enrollments.add(new Enrollment((User) people.get(0), Course.getCourse(courses, "Hrvatski").get()));
        enrollments.add(new Enrollment((User) people.get(2), Course.getCourse(courses, "Matematika").get()));
        enrollments.add(new Enrollment((User) people.get(3), Course.getCourse(courses, "Engleski").get()));
        enrollments.add(new Enrollment((User) people.get(4), Course.getCourse(courses, "Francuski").get()));

        for (Enrollment enrollment : enrollments) {
            User user = enrollment.getUser();
            Course course = enrollment.getCourse();
            System.out.println(user.getName() + " (age: " + user.getAge() + ") is enrolled in course: "
                    + course.getName() + " (price: " + course.getPrice() + ").");
        }

        System.out.println(Person.getYoungestPerson(people).getName() + " is the youngest person.");

        Map<Course, List<Enrollment>> enrollmentsByCourse = enrollments.stream()
                .collect(Collectors.groupingBy(Enrollment::getCourse));

        Course math = courses.stream()
                .filter(c -> c.getName().equals("Matematika"))
                .findFirst()
                .orElse(null);

        if (math != null) {
            List<Enrollment> mathEnrollments = enrollmentsByCourse.get(math);
            mathEnrollments.forEach(e -> System.out.println(e.getUser().getName()));
        }

        List<Person> adultsSorted = people.stream()
                .filter(p -> p.getAge() >= 18)
                .sorted(Comparator.comparing(Person::getName))
                .toList();

        for (Person adult : adultsSorted) {
            System.out.println(adult.getAge() + " " + adult.getAge());
        }

    }

}