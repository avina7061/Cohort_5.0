package com.DemoSpringBootProject.Module1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class Module1Application implements CommandLineRunner {
     @Autowired
     PaymentService paymentService1;

     @Autowired
     PaymentService paymentService2;



    public static void main(String[] args) {
        SpringApplication.run(Module1Application.class, args);
    }

    @Override
    public void run(String... args) {
        paymentService1.pay();
        paymentService2.pay();

        //This satisfy the singlaton principle of bean

        System.out.println(paymentService1.hashCode());
        System.out.println(paymentService2.hashCode());
    }
}