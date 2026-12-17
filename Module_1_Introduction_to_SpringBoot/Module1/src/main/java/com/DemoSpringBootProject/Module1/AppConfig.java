package com.DemoSpringBootProject.Module1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


@Configuration
public class AppConfig {

    /*  @Bean is used to manually create an object and register it as a Spring Bean in the IoC container.
      It is useful when we want to configure or control bean creation through a method. */
    @Bean
//    @Scope("prototype")
    // if i use scope as prototype it create different bean and not follow the singlaton pattern. we also be able to make scope as ("request")

    PaymentService paymentService() {
        return new PaymentService();
    }
}

