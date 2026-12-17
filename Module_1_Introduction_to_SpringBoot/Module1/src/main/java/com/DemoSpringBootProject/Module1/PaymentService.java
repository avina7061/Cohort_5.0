package com.DemoSpringBootProject.Module1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


public class PaymentService {
    public void pay(){
        System.out.println("Paying...");
    }

    @PostConstruct
    public void afterBeanCreated(){
        System.out.println("bean created successfully.");
    }

    @PreDestroy
    public void beforeDistroyBean(){
        System.out.println("before distroy the bean.");
    }
}
