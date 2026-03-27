package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) throws LifecycleException {

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.setBaseDir("temp");

        String contextPath = "";
        String docBase = new File(".").getAbsolutePath();

        Context context = tomcat.addContext(contextPath, docBase);

        Tomcat.addServlet(context, "BookServlet", new BookServlet());
        Tomcat.addServlet(context, "MemberServlet", new MemberServlet());
        Tomcat.addServlet(context, "BorrowingServlet", new BorrowingServlet());
        context.addServletMappingDecoded("/books", "BookServlet");
        context.addServletMappingDecoded("/members", "MemberServlet");
        context.addServletMappingDecoded("/borrowings", "BorrowingServlet");


        tomcat.start();
        tomcat.getConnector();
        tomcat.getServer().await();
    }


}
