package com.kiya.zara.service;

import com.kiya.zara.model.Zara;
import com.kiya.zara.repo.ZaraRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZaraService {

    ZaraRepo zaraRepo;

    public ZaraRepo getZaraRepo() {
        return zaraRepo;
    }
    @Autowired
    public void setZaraRepo(ZaraRepo zaraRepo) {
        this.zaraRepo = zaraRepo;
    }

    public void findBestShowroom(Zara zara){
        System.out.println("Zara findBestShowroom");
        zaraRepo.add(zara);
    }

    public List<Zara> getAllShowRooms() {
        return zaraRepo.findAll();
    }
}
