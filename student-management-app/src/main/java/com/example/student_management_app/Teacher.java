package com.example.student_management_app;

public class Teacher {

    private int teacherId;
    private String name;
    private int age;
    private int noOfStudent;

    public Teacher() {
    }

    public Teacher(int teacherId, String name, int age) {
        this.teacherId = teacherId;
        this.name = name;
        this.age = age;
        this.noOfStudent = 0;
    }


    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getNoOfStudent() {
        return noOfStudent;
    }

    public void setNoOfStudent(int noOfStudent) {
        this.noOfStudent = noOfStudent;
    }
}
