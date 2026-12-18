package com.Cohort_50.Assignment_1;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("sts")
public class Strawberry_2 implements Syrup{

    @Override
    public void getSyrupType() {
        System.out.println("Strawberry syrup added...");
    }
}
