package br.com.miguel.workouttracker.domain;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

public class GymMember extends Person{
    private Map<String, Double> records = new LinkedHashMap<>();

    public GymMember(String firstName, String lastName, LocalDate birthDate) {
        super(firstName, lastName, birthDate);
    }

    public Map<String, Double> getRecords() {
        return records;
    }

    public void setRecords(Map<String, Double> records) {
        this.records = records;
    }

}
