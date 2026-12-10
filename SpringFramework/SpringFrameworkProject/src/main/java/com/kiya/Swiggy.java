package com.kiya;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Swiggy{
    private String restaurant;
    private String food;
    private Employee employee;

    public Employee getEmployee() {
        return employee;
    }
    @Autowired
    @Qualifier("deliveryPartner")
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    //    public Employee getSupportTeam() {
//        return supportTeam;
//    }
//
//    public void setSupportTeam(Employee supportTeam) {
//        this.supportTeam = supportTeam;
//    }
//
//    public Employee getDeliveryPartner() {
//        return deliveryPartner;
//    }
//
//    public void setDeliveryPartner(Employee deliveryPartner) {
//        this.deliveryPartner = deliveryPartner;
//    }

    public String getRestaurant() {
        return restaurant;
    }
    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }
    public String getFood() {
        return food;
    }
    public void setFood(String food) {
        this.food = food;
    }

    public void showDetails(){
        System.out.println("List of swiggy food: "+food+" ,Restaurant: "+restaurant);
        System.out.println("Details of swiggy delivery partner: ");
        employee.showEmployeeDetails();
//        System.out.println("Details of swiggy support partner: ");
//        employee.showEmployeeDetails();
    }

}