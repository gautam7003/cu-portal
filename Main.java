package com.cu.portal;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import com.cu.portal.util.DatabaseConfig;
import com.cu.portal.servlet.*;

import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {
        // Initialize Database
        DatabaseConfig.initializeDatabase();

        // Setup Tomcat
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8081);
        tomcat.getConnector(); // trigger connector creation

        // Define context
        File webappDir = new File("src/main/webapp");
        if (!webappDir.exists()) {
            webappDir.mkdirs();
        }
        Context context = tomcat.addWebapp("", webappDir.getAbsolutePath());

        // Register Servlets
        Tomcat.addServlet(context, "authServlet", new AuthServlet());
        context.addServletMappingDecoded("/login", "authServlet");
        context.addServletMappingDecoded("/register", "authServlet");

        Tomcat.addServlet(context, "logoutServlet", new LogoutServlet());
        context.addServletMappingDecoded("/logout", "logoutServlet");

        Tomcat.addServlet(context, "profileServlet", new ProfileServlet());
        context.addServletMappingDecoded("/profile", "profileServlet");

        Tomcat.addServlet(context, "courseServlet", new CourseServlet());
        context.addServletMappingDecoded("/courses", "courseServlet");

        System.out.println("Starting Tomcat server on port 8081...");
        tomcat.start();
        tomcat.getServer().await();
    }
}
