package com.iuri.desafio.domain;

public class Course extends Content{

    private int workLoad;

    public int getWorkLoad() {
        return workLoad;
    }

    public void setWorkLoad(int workLoad) {
        this.workLoad = workLoad;
    }

    @Override
    public double calculateXP() {
        return DEFAULT_XP * workLoad;
    }

    @Override
    public String toString() {
        return "Course{" +
                "workLoad=" + workLoad +
                '}';
    }
}
