package co.gov.sdp.spdd.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;

/**
 * Clase AppwebApplication
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@SpringBootApplication
@EntityScan(basePackageClasses = {AppwebApplication.class})
@ComponentScan(basePackages = {"co.gov.sdp"})
public class AppwebApplication extends SpringBootServletInitializer {

    /**
     * Metodo main
     * @param args      String[] que contiene la informacion de args
     */
    public static void main(String[] args) {
        SpringApplication.run(AppwebApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(applicationClass);
    }

    private static Class<AppwebApplication> applicationClass = AppwebApplication.class;

}
