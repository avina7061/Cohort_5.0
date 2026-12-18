package com.Cohort_50.Assignment_1;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("chs")
public class Chocolate_2 implements Syrup{


    @Override
    public void getSyrupType() {
        System.out.println("Chocolate syrup added...");
    }
}
