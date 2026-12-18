package com.Cohort_50.Assignment_1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chf")
public class Chocolate_1 implements Frosting{

    @Override
    public void getFrostingType() {
        System.out.println("Chocolate frosting added...");
    }
}
