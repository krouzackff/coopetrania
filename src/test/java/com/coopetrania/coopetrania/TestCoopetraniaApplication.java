package com.coopetrania.coopetrania;

import org.springframework.boot.SpringApplication;

public class TestCoopetraniaApplication {

    public static void main(String[] args) {
        SpringApplication.from(CoopetraniaApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
