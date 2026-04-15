package com.ai.ai4learn;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.ai.ai4learn.mapper")
@SpringBootApplication
public class Ai4learnApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ai4learnApplication.class, args);
    }

}
