package com.klu.Autowiring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AutoWiringDemo 
{
    public static void main(String args[])
    {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("***Autowiring Demo using Setter DI through App Config & Annotations***");

        Movie movie = context.getBean("moviebean", Movie.class);
        System.out.println(movie.toString());

        Director director = context.getBean("directorbean", Director.class);
        System.out.println(director.toString());

        context.close();
    }
}