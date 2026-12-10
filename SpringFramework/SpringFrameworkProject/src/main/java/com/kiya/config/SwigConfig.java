package com.kiya.config;

import com.kiya.DeliveryPartner;
import com.kiya.Employee;
import com.kiya.SupportTeam;
import com.kiya.Swiggy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.kiya")
public class SwigConfig {
// @Bean
// public Swiggy swiggy(@Qualifier("deliveryPartner") Employee employee){
//     Swiggy sw=new Swiggy();
//     sw.setFood("Briyani");
//     sw.setRestaurant("PalmShore");
//     sw.setEmployee(employee);
//     return sw;
// }
// @Bean
//    public DeliveryPartner deliveryPartner(){
//     return new DeliveryPartner("Braha", "Chennai");
// }
//
//    @Bean
//    //@Primary
//    public SupportTeam supportTeam() {
//        return new SupportTeam("Ilakkiyaa", "Morning");
//    }
 }

