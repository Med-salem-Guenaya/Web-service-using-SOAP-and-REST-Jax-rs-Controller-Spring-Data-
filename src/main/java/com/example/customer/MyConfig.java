package com.example.customer;

import com.example.customer.web.CustomerRestJaxRSAPI;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// @Configuration indicates that the class has @Bean definition methods, so Spring container can process the class and generate Spring Beans to be used in the application
public class MyConfig {
    //@Bean
    //^^commenting this @Bean disables jersy.
    public ResourceConfig resourceConfig(){
        ResourceConfig jerseyServlet = new ResourceConfig();
        jerseyServlet.register(CustomerRestJaxRSAPI.class);
        return jerseyServlet;
    }
}
