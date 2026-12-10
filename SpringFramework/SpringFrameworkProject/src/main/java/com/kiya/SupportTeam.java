package com.kiya;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class SupportTeam implements Employee {
    private String sName;
    private String shift;

    public String getsName() {
        return sName;
    }

    public void setsName(String sName) {
        this.sName = sName;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public SupportTeam(@Value("Braha") String sName, @Value("Dubai") String shift) {
        this.sName = sName;
        this.shift = shift;
    }

    @Override
    public void showEmployeeDetails() {
        System.out.println("Name: " + sName);
        System.out.println("Shift: " + shift);
    }

}
