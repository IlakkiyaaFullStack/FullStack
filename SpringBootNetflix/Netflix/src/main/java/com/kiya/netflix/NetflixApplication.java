package com.kiya.netflix;

import com.kiya.netflix.model.Language;
import com.kiya.netflix.model.NetflixMain;
import com.kiya.netflix.service.NetflixService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class NetflixApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(NetflixApplication.class, args);
        NetflixMain application =  context.getBean(NetflixMain.class);
        application.showMovies();
        NetflixService netflixService = context.getBean(NetflixService.class);
        Language language = context.getBean(Language.class);
        netflixService.addMovies(language);
    }

}
