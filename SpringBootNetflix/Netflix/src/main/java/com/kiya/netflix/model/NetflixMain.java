package com.kiya.netflix.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class NetflixMain {
    @Value("Heyy have fun!")
   String logo;
    MovieInterface movieInterface;

    public String getLogo() {
        return logo;
    }

    public MovieInterface getMovieInterface() {
        return movieInterface;
    }
    @Autowired
    @Qualifier("language")
    public void setMovieInterface(MovieInterface movieInterface) {
        this.movieInterface = movieInterface;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
    public void showMovies() {
        System.out.println("Movie list");
        movieInterface.displayList();
        System.out.println(getLogo());
    }
}
