package com.capg.springboot.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SCMS2EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SCMS2EurekaServerApplication.class, args);
    }
}
