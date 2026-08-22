package br.com.miguel.workouttracker.domain;

import java.time.LocalDate;

public class GymMember extends Person{
    public GymMember(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate);
    }
}
