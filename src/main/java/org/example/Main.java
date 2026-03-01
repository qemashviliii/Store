package org.example;


import jakarta.servlet.Servlet;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import java.io.File;


public class Main {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir("temp");
        tomcat.setPort(8080);

        String contextPath = "";
        String docBase = new File(".").getAbsolutePath();

        Context context = tomcat.addContext(contextPath, docBase);
        Tomcat.addServlet(context, "dataServlet", new dServlet());
          context.addWelcomeFile("index.html");
        context.addServletMappingDecoded("/data/*", "dataServlet");



        tomcat.start();
        tomcat.getConnector();
        tomcat.getServer().await();
    }
}