
package com.kiya.zara.model;

import org.springframework.stereotype.Component;

@Component
public class Zara {
    private int zaraId;
    private String category;
    private String location;
    private String rating;
    private String phoneNo;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public int getZaraId() {
        return zaraId;
    }

    public void setZaraId(int zaraId) {
        this.zaraId = zaraId;
    }

    @Override
    public String toString() {
        return "Zara{" +
                "zaraId=" + zaraId +
                ", category='" + category + '\'' +
                ", location='" + location + '\'' +
                ", rating='" + rating + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                '}';
    }
}
