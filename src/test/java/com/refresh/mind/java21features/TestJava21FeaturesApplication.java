package com.refresh.mind.java21features;

import org.springframework.boot.SpringApplication;

public class TestJava21FeaturesApplication {

    public static void main(String[] args) {
        SpringApplication.from(Java21FeaturesApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
