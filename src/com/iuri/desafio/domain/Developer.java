package com.iuri.desafio.domain;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Developer {
    private String name;
    private Set<Content> enrolledContent = new LinkedHashSet<>();
    private Set<Content> finishedContent = new LinkedHashSet<>();

    public void enrollOnBootcamp(Bootcamp bootcamp) {
        enrolledContent.addAll(bootcamp.getContents());
        bootcamp.getEnrolledDevs().add(this);
    }

    public void advance() {
        var content = enrolledContent.stream().findFirst();
        if (content.isEmpty()) {
            System.out.println("Você não está matriculado no Bootcamp.");
            return;
        }
        content.ifPresent(value -> finishedContent.add(value));
        content.ifPresent(value -> enrolledContent.remove(value));
    }

    public double calculateTotalXP() {
        return finishedContent
                .stream()
                .mapToDouble(Content::calculateXP)
                .sum();
    }

    public Set<Content> getFinishedContent() {
        return finishedContent;
    }

    public void setFinishedContent(Set<Content> finishedContent) {
        this.finishedContent = finishedContent;
    }

    public Set<Content> getEnrolledContent() {
        return enrolledContent;
    }

    public void setEnrolledContent(Set<Content> enrolledContent) {
        this.enrolledContent = enrolledContent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Developer{" +
                "name='" + name + '\'' +
                ", enrolledContent=" + enrolledContent +
                ", finishedContent=" + finishedContent +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Developer developer = (Developer) o;
        return Objects.equals(name, developer.name) && Objects.equals(enrolledContent, developer.enrolledContent) && Objects.equals(finishedContent, developer.finishedContent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, enrolledContent, finishedContent);
    }
}
