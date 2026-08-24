package br.com.miguel.workouttracker.domain;

import java.util.Objects;

public class Exercise {
    private String name;

    public Exercise(String name) {
        this.name = Objects.requireNonNull(name, "Exercise name cannot be null");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
