package org.example;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.example.config.WebConfig;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class Main
{
    public static void main(String[] args) throws LifecycleException {
        /*
            Here we have to write lot of Boiler plate code unlike springboot.
            In springboot we have auto configuration i.e spring-boot-stater-web, we use @SpringBootApplication which internally it use @EnableAutoConfiguration.
         */

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8081);
        tomcat.getConnector(); // to listen to port 8080.

        String contextPath = "";
        // In servlet we put .war file inside apache-tomcat/webapps
        String webApp = new File("src/main/webapp").getAbsolutePath(); // getAbsolutePath take path from root.
        Context context = tomcat.addContext(contextPath, webApp);

        // Create a IOC container.
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);

        // Create a Dispatcher servlet which internally use HandlerMapping which internally need IOC conatiner to scan all beans and craete a mapping table, so provide springContext to DispatcherServlet.
        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);
        tomcat.addServlet(contextPath, "dispatcherServlet", dispatcherServlet);
        context.addServletMapping("/", "dispatcherServlet"); // whenever any empty request comes means any request as all request starts with /, map it to DispatcherServlet.

        tomcat.start();
        System.out.println("Tomcat Started on port 8081");

        // This makes keeps tomcat server runnning or to make tomcat server keep listening to port 8081.
        tomcat.getServer().await();
    }
}