package com.kiya;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="alientable")
public class Alien {
    @Id
    private int aId;
    @Column(name="AlienName")
    private String aName;
    @OneToMany(mappedBy = "alien")
    private List<Laptop> laptops;


    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    public int getaId() {
        return aId;
    }

    public void setaId(int aId) {
        this.aId = aId;
    }

    public String getaName() {
        return aName;
    }

    public void setaName(String aName) {
        this.aName = aName;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aId=" + aId +
                ", aName='" + aName + '\'' +
                ", laptop=" + laptops +
                '}';
    }
}
