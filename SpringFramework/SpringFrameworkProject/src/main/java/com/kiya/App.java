package com.kiya;

import com.kiya.config.SwigConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        //ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
        ApplicationContext context = new AnnotationConfigApplicationContext(SwigConfig.class);
        Swiggy sw= context.getBean( Swiggy.class);
        sw.showDetails();

    }
}
