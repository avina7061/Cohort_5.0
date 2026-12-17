package com.DemoSpringBootProject.Module1;

import com.DemoSpringBootProject.Module1.impl.EmainNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1Application implements CommandLineRunner {
//     @Autowired
//     PaymentService paymentService1;
//
//     @Autowired
//     PaymentService paymentService2;

    //    @Autowired
   final NotificationService notificationService;
    // if you use final as keyword so after initialization you cant change it

    public Module1Application(@Qualifier("EmailNotif") NotificationService notificationService) {
        this.notificationService = notificationService;//Constructor DI.
    }

//    @Autowired
//    public void setNotificationServiceMap(@Qualifier("EmailNotif") NotificationService notificationService) {
//        this.notificationService = notificationService; // Setter DI
//    }

    /*
    Note 1: Resolving Multiple Implementations of an Interface

When multiple classes implement the same interface (e.g., NotificationService) and we use @Autowired, Spring gets confused about which implementation to inject because multiple matching beans are available.

We can resolve this ambiguity using:
1. @Primary – Marks one implementation as the default choice.
2. @Qualifier – Specifies exactly which implementation should be injected.
3. @ConditionalOnBean – Conditionally creates a bean only if another specified bean exists. It does not directly resolve injection ambiguity.
Remember: Use @Primary or @Qualifier to resolve multiple implementation conflicts.
    */


    public static void main(String[] args) {
        SpringApplication.run(Module1Application.class, args);
    }

    // we can use map to use all beans
    @Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();

    @Override
    public void run(String... args) {
//        paymentService1.pay();
//        paymentService2.pay();

        //This satisfy the singlaton principle of bean

//        System.out.println(paymentService1.hashCode());
//        System.out.println(paymentService2.hashCode());


        notificationService.send("Hello");

        // we can use map to use all beans
        for (var notificationService : notificationServiceMap.entrySet()) {
            System.out.println(notificationService.getKey());
            notificationService.getValue().send("Hello sakira");
        }

    }
}