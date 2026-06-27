package com.duoc.mscheckout;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MscheckoutApplication {

    public static void main(String[] args) {
        SpringApplication.run(MscheckoutApplication.class, args);
    }

}