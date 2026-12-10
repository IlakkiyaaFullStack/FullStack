package com.kiya.netflix.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class Language implements MovieInterface {
    List<String> languages;

    public List<String> getLanguages() {
        return languages;
    }
    @Value(value = "{English,Korean,Malayalam}")
    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }
    @Override
    public void displayList(){
        for(String language : languages){
            System.out.println(language);
        }
    }
}
