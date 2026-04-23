package com.re.srs.model;

import java.time.LocalDate;

public class Course {
    private int id;
    private String code;
    private String name;
    private String description;
    private String teacher;
    private String duration;
    private String level; // Beginner, Intermediate, Advanced
    private double price;
    private LocalDate startDate;
    private int studentCount;
    private boolean full;

    public Course() {
    }

    public Course(int id, String code, String name, String description, String teacher, String duration, String level, double price, LocalDate startDate, int studentCount, boolean full) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.teacher = teacher;
        this.duration = duration;
        this.level = level;
        this.price = price;
        this.startDate = startDate;
        this.studentCount = studentCount;
        this.full = full;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }
}
