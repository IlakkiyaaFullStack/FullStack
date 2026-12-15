package com.kiya.phoenix;

public class Phoenix {
    private int mallId;
    private String mallName;




    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public int getMallId() {
        return mallId;
    }

    public void setMallId(int mallId) {
        this.mallId = mallId;
    }


    @Override
    public String toString() {
        return "Phoenix{" +
                "mallId=" + mallId +
                ", mallName='" + mallName + '\'' +
                '}';
    }
}
