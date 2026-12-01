package org.society;

import java.util.Random;

public class Person {

    private Random random = new Random();

    private double money;
    private double price;
    private int food;
    private int stock;
    private int job;

    public Person(int job) {
        money = random.nextInt(100);
        price = random.nextDouble(0.2500, 1.7501);
        food = 5;
        stock = 2;
        this.job = job;
    }

    public void baught() {
        
    }


}
