package br.com.miguel.workouttracker;

import br.com.miguel.workouttracker.domain.Exercise;
import br.com.miguel.workouttracker.domain.GymMember;
import br.com.miguel.workouttracker.service.WorkoutTrackerService;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        WorkoutTrackerService workoutTrackerService = new WorkoutTrackerService();
        GymMember gm1 = new GymMember("Miguel", "Silva", LocalDate.of(2007, 5, 13));
        Exercise ex1 = new Exercise("Work Bench");
        Exercise ex2 = new Exercise("Lat Pulldown");

        workoutTrackerService.addExercise(gm1,ex1, 85);
        workoutTrackerService.addExercise(gm1,ex2, 97);
        workoutTrackerService.displayRecords(gm1);
    }
}
