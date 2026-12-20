package com.Avina.SpringBootWeb.config;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class MapperConfig {


    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
