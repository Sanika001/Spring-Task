package com.day09;

public class resume {

    String degree;
    int experience;

    resume() {
        System.out.println("Resume class constructor called");
    }

    public resume(String degree, int experience) {
        System.out.println("Resume class parameterized");
        this.degree = degree;
        this.experience = experience;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        System.out.println("Resume degree setter called");
        this.degree = degree;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        System.out.println("Resume experience setter called");
        this.experience = experience;
    }

    @Override
    public String toString() {
        return "Resume [degree=" + degree + ", experience=" + experience + "]";
    }
}