package com.example.studentmanagement;

public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private int age;

    public Student(int id, String name, String email, String course, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    public Student(String name, String email, String course, int age) {
        this(0, name, email, course, age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-22s %-28s %-18s %3d", id, name, email, course, age);
    }
}
