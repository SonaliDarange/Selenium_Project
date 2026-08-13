package com.practice;

import org.testng.annotations.Test;

public class DependsOnTest {

    @Test(priority = 0, invocationCount = 3)
    void fruit() {
        System.out.println("Fruit");
    }

    @Test(priority = 1)
    void seed() {
        System.out.println("Seeds");
    }

    @Test(
        priority = 2,
        dependsOnMethods = {"fruit", "seed"},
        invocationCount = 100,
        threadPoolSize = 10
    )
    void apple() {
        System.out.println("Apples");
    }

    @Test(
        priority = 3,
        dependsOnMethods = "fruit",
        invocationCount = 4,
        invocationTimeOut = 300
    )
    void grapes() {
        System.out.println("Grapes");
    }
}