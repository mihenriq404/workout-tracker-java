package br.com.miguel.workouttracker.domain;

public class Exercise {
    private String name;
    private int set;
    private Double weight;
    private int reps;

    public Exercise(String name, int set, int reps) {
        this.name = name;
        this.set = set;
        this.reps = reps;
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

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public void trainingVolumeCalculation() {
        System.out.println("Your training volume at: " + name + "is: " + set * (reps + weight) + " kg");
    }
}
