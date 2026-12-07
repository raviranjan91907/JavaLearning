package com.jersey;


import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Root {

    private String name;
    private int points;

    public int getPoints() {
        return points;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getName() {
        return name;
    }
}
