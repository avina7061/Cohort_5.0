package com.DemoSpringBootProject.Module1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;


@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")// if i use scope as prototype it create different bean and not follow the singlaton pattern.
    // we also be able to make scope as ("request")
    PaymentService paymentService(){
        return new PaymentService();
    }
}
