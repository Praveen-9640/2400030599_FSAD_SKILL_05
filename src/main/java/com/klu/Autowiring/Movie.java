package com.klu.Autowiring;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

public class Movie 
{
    private int id;
    private String name;
    private boolean status;
    private List<String> actors;

    @Autowired
    private Director director;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isStatus() {
        return status;
    }

    public List<String> getActors() {
        return actors;
    }

    public Director getDirector() {
        return director;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setActors(List<String> actors) {
        this.actors = actors;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    @Override
    public String toString() {
        return "Movie [id=" + id + ", name=" + name + ", status=" + status + ", actors=" + actors + ", director=" + director + "]";
    }
}