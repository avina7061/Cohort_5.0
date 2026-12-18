package com.Cohort_50.Assignment_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;


    public CakeBaker(@Qualifier("stf") Frosting frosting, @Qualifier("chs") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake() {
        frosting.getFrostingType();
        syrup.getSyrupType();

        System.out.println("Cake is ready!");
    }
}