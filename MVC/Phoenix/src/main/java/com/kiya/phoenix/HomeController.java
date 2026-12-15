package com.kiya.phoenix;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
    @RequestMapping("/home")
    public String showHome(){
        System.out.println("Home..");
        return "Home";
    }
//    @RequestMapping("/feedback")
//    public ModelAndView feedback(@RequestParam("happinessIndex") int happinessIndex,@RequestParam("satisfactoryScore") int satisfactoryScore, ModelAndView mv){
//
//        int averageScore = (happinessIndex+satisfactoryScore)/2;
//        mv.addObject("score", averageScore);
//        mv.setViewName("feedback");
//        return mv;
//    }
    @RequestMapping("/mall")
    public String showMallDetails(Phoenix phoenix){
//        phoenix.setMallId(1);
//        phoenix.setMallName("Phoenix Market City");
//        phoenix.setMallAddress("Velachery");
//        phoenix.setMallPhone("123456789");
        return "Result";

    }
}
