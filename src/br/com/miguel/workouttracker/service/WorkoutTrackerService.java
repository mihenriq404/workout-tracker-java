package br.com.miguel.workouttracker.service;

import br.com.miguel.workouttracker.domain.Exercise;
import br.com.miguel.workouttracker.domain.GymMember;

import java.util.Map;

public class WorkoutTrackerService {

    public void addExercise(GymMember gymMember,Exercise exercise, double maxWeight) {
        Map<String, Double> records = gymMember.getRecords();
        if (maxWeight < 0){
            System.err.println("Warning: maxWeight cannot be negative");
            return;
        }
        records.put(exercise.getName(),maxWeight);
    }

    public void removeExercise(GymMember gymMember,Exercise exercise) {
        Map<String, Double> records = gymMember.getRecords();
        records.remove(exercise.getName());
    }

    public void displayRecords(GymMember gymMember) {
        System.out.println(gymMember.getFirstName().toUpperCase() + " RECORDS");
        System.out.println("--------------------------------");
        System.out.println(gymMember.getRecords());
    }
}
