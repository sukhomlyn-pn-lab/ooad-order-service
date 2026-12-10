package ua.edu.ucu.apps.orders.mail;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/** A customer whose ids are assigned automatically, in order, starting from 0. */
public class Client {
    private static final AtomicInteger NEXT_ID = new AtomicInteger(0);

    private final int id;
    private final String name;
    private final int age;
    private final Sex sex;
    private final String email;

    public Client(String name, int age, Sex sex, String email) {
        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
        this.id = NEXT_ID.getAndIncrement();
        this.name = Objects.requireNonNull(name, "name");
        this.age = age;
        this.sex = Objects.requireNonNull(sex, "sex");
        this.email = Objects.requireNonNull(email, "email");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public String getEmail() {
        return email;
    }
}
