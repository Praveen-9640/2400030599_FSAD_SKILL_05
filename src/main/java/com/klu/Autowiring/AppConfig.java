package com.klu.Autowiring;

import java.util.Arrays;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig 
{
    @Bean(name="moviebean")
    public Movie movie()
    {
        Movie m = new Movie();
        m.setId(1);
        m.setName("Inception");
        m.setStatus(true);
        m.setActors(Arrays.asList("Leonardo", "Joseph", "Tom Hardy"));
        m.setDirector(director());
        return m;
    }

    @Bean(name="directorbean")
    public Director director()
    {
        Director d = new Director();
        d.setDid(101);
        d.setDname("Christopher Nolan");
        d.setExperience(20);
        d.setNationality("British-American");
        return d;
    }
}