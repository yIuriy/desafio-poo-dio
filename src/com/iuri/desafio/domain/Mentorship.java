package com.iuri.desafio.domain;

import java.time.LocalDate;

public class Mentorship extends Content{
    private LocalDate date;

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public double calculateXP() {
        return DEFAULT_XP + 20;
    }

    @Override
    public String toString() {
        return "Mentorship{" +
                "date=" + date +
                '}';
    }
}
