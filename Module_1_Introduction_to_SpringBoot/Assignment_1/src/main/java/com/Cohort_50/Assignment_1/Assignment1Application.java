
package com.Cohort_50.Assignment_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class Assignment1Application implements CommandLineRunner {

    final CakeBaker cakeBaker;

    public Assignment1Application(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

    public static void main(String[] args) {
        SpringApplication.run(Assignment1Application.class, args);
    }

    @Override
    public void run(String... args) {
        cakeBaker.bakeCake();
    }
}
