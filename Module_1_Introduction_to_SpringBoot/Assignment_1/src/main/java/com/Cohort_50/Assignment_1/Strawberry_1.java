package com.Cohort_50.Assignment_1;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("stf")
public class Strawberry_1 implements Frosting{

    @Override
    public void getFrostingType() {
        System.out.println("Strawberry frosting added...");
    }
}
