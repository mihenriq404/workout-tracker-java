package br.com.miguel.workouttracker.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Person {
    protected String firstName;
    protected String lastName;
    private LocalDate birthDate;
    private Double weight;
    private Double height;

    public Person(String firstName, String lastName, LocalDate birthDate) {
        this.firstName = Objects.requireNonNull(firstName, "First name is required.");
        this.lastName = Objects.requireNonNull(lastName, "Last name is required.");
        this.birthDate = Objects.requireNonNull(birthDate, "Birth date is required.");
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = Objects.requireNonNull(firstName, "First name cannot be null.");
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = Objects.requireNonNull(lastName, "Last name cannot be null.");
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = Objects.requireNonNull(birthDate, "Birth date cannot be null.");
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }
}
