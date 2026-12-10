package com.kiya.zara;

import com.kiya.zara.model.Zara;
import com.kiya.zara.service.ZaraService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class ZaraApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(ZaraApplication.class, args);
        Zara zara =  context.getBean(Zara.class);
        zara.setZaraId(3);
        zara.setCategory("Clothing");
        zara.setLocation("Velachery");
        zara.setRating("9");
        zara.setPhoneNo("123456789");
        ZaraService zaraService = (ZaraService) context.getBean("zaraService");
        zaraService.findBestShowroom(zara);
        List<Zara> zaraShowrooms = zaraService.getAllShowRooms();
        System.out.println("ZaraShowrooms: "+zaraShowrooms);
    }

}
