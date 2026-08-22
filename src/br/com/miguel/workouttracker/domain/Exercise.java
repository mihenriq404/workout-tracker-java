package br.com.miguel.workouttracker.domain;

import java.util.Objects;

public class Exercise {
    private String name;
    private int set;
    private Double maxWeight;
    private int reps;

    public Exercise(String name, int set, int reps, Double maxWeight) {
        this.name = Objects.requireNonNull(name, "Exercise name cannot be null");
        this.set = set;
        this.reps = reps;
        this.maxWeight = Objects.requireNonNull(maxWeight, "The maximum weight cannot be null");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSet() {
        return set;
    }

    public void setSet(int set) {
        this.set = set;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public Double getMaxWeight() {
        return maxWeight;
    }

    public void setMaxWeight(Double maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void trainingVolumeCalculation() {
        System.out.println("Your training volume at: " + name + "is: " + set * (reps + maxWeight) + " kg");
    }
}
