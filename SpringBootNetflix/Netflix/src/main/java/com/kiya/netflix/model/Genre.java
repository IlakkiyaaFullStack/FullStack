package com.kiya.netflix.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
@Primary
public class Genre implements MovieInterface {
    List<String> genre;

    public List<String> getGenre() {
        return genre;
    }

    @Value(value="{Thriller,Romcom,Fiction}")
    public void setGenre(List<String> genre) {
        this.genre = genre;
    }

    @Override
    public void displayList(){
        for(String genre: genre){
            System.out.println(genre);
        }
    }
}
