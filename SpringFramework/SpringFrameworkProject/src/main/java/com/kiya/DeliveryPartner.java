package com.kiya;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
@Scope("prototype")
public class DeliveryPartner implements Employee {
    private String dName;
    private String dLocation;
    public DeliveryPartner(@Value("Ikki") String dName, @Value("Chennai") String dLocation) {
        this.dName = dName;
        this.dLocation = dLocation;
    }

    public String getdName() {
        return dName;
    }


    public void setdName(String dName) {
        this.dName = dName;
    }


    public String getdLocation() {
        return dLocation;
    }

    public void setdLocation(String dLocation) {
        this.dLocation = dLocation;
    }
    @Override
    public void showEmployeeDetails()  {
        System.out.println("Name: "+getdName());
        System.out.println("Location: "+getdLocation());
    }
}
