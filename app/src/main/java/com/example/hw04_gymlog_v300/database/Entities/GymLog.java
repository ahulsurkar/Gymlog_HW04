package com.example.hw04_gymlog_v300.database.Entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.example.hw04_gymlog_v300.database.GymLogDatabase;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity(tableName = GymLogDatabase.GYM_LOG_TABLE)
public class GymLog {
    @PrimaryKey(autoGenerate = true)

    private int id;
    private String Exercise;
    private double Weight;
    private int reps;
    private LocalDateTime date;
    private int userId;
    public GymLog() {}

    public GymLog(String exercise, double weight, int reps,int userId) {
        Exercise = exercise;
        Weight = weight;
        this.reps = reps;
        this.userId=userId;
        date= LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getExercise() {
        return Exercise;
    }

    public void setExercise(String exercise) {
        Exercise = exercise;
    }

    public double getWeight() {
        return Weight;
    }

    public void setWeight(double weight) {
        Weight = weight;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GymLog log = (GymLog) o;
        return id == log.id && Double.compare(Weight, log.Weight) == 0 && reps == log.reps && userId == log.userId && Objects.equals(Exercise, log.Exercise) && Objects.equals(date, log.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, Exercise, Weight, reps, date, userId);
    }

    @Override
    public String toString() {
        return Exercise + '\n' +
                "weight: " + Weight + '\n' +
                "reps:" + reps + '\n' +
                "date:" + date.toString() + '\n' +
                "=-=-=-=-=-=\n";
    }


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
