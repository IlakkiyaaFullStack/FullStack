package com.kiya.netflix.service;

import com.kiya.netflix.model.Language;
import com.kiya.netflix.repository.NetflixRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NetflixService {
    @Autowired
    private NetflixRepo netflixRepo;
    public void addMovies(Language language){
        netflixRepo.saveMovies(language);
    }
    public void streamMovies(){
        System.out.println("Streaming movies"   );

    }
}
