package com.kiya.netflix.repository;

import com.kiya.netflix.model.Language;
import org.springframework.stereotype.Repository;

@Repository
public class NetflixRepo {
    public void saveMovies(Language language) {
        System.out.println("NetflixRepo save movies");

    }
}
