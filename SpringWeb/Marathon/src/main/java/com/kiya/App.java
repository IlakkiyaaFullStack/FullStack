package com.kiya;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws LifecycleException
    {
        Tomcat tomcat = new Tomcat();
        Context ctx= tomcat.addContext("","");
        Tomcat.addServlet(ctx,"Marathon", new Marathon());
        ctx.addServletMappingDecoded("/marathon","Marathon");
        tomcat.start();
        tomcat.getServer().await();
    }
}
