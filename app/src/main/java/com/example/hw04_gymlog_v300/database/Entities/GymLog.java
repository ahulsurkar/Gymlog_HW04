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
    public GymLog() {}

    public GymLog(String exercise, double weight, int reps) {
        Exercise = exercise;
        Weight = weight;
        this.reps = reps;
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
        if (!(o instanceof GymLog)) return false;
        GymLog gymLog = (GymLog) o;
        return id == gymLog.id && Double.compare(Weight, gymLog.Weight) == 0 && reps == gymLog.reps && Objects.equals(Exercise, gymLog.Exercise) && Objects.equals(date, gymLog.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, Exercise, Weight, reps, date);
    }

    @Override
    public String toString() {
        return "GymLog{" +
                "id=" + id +
                ", Exercise='" + Exercise + '\'' +
                ", Weight=" + Weight +
                ", reps=" + reps +
                ", date=" + date +
                '}';
    }
}
