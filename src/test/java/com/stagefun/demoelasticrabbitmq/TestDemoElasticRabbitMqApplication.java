package com.stagefun.demoelasticrabbitmq;

import org.springframework.boot.SpringApplication;

public class TestDemoElasticRabbitMqApplication {

    public static void main(String[] args) {
        SpringApplication.from(DemoElasticRabbitMqApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
