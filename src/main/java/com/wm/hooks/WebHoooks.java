package com.wm.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class WebHoooks {

    @BeforeAll
    public static void initialize(){
        System.out.println("Initialize Driver & Reports");
    }

    @Before
    public static void beforeEveryScenario(){
        System.out.println("BeforeEveryScenario");
    }

    @BeforeStep
    public static void beforeEveryStep(){
        System.out.println("BeforeEveryStep");
    }
}
