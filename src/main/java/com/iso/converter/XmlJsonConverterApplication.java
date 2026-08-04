package com.iso.converter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class XmlJsonConverterApplication {

    public static void main(String[] args) {
        SpringApplication.run(XmlJsonConverterApplication.class, args);
    }

}
