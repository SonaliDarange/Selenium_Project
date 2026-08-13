package com.practice;

import org.testng.annotations.Test;

public class PriorityTest {

    @Test(priority = 0)
    public void createMethod() {
        System.out.println("Create Method");
    }

    @Test(priority = 1, enabled = false)
    public void secondMethod() {
        System.out.println("Second Method");
    }
}