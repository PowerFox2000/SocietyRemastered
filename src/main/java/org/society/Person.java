package org.society;

import java.util.ArrayList;
import java.util.Random;

public class Person {

    private final Random random = new Random();

    private double money;
    private final double price;
    private int food;
    private int stock;
    private int job;
    private boolean alive;

    public Person(int job) {
        money = random.nextInt(100);
        price = random.nextDouble(0.2500, 1.7501);
        food = 5;
        stock = 2;
        this.job = job;
        alive = true;
    }

    public void Bought() {
        money += price;
        stock --;
    }

    private void spend(int stockIncrease, int moneySpent) {
        stock += stockIncrease;
        money -= moneySpent;
    }

    private void buyFrom(ArrayList<Person> population, boolean buyFood) {
        ArrayList<Person> foundPeople = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Person person = population.get(random.nextInt(population.size()));
            if (!person.isAlive()) continue;
            if (person.equals(this)) continue;



        }
    }

    public void Update(ArrayList<Person> population) {
        if (!alive) return;

        if (stock < 6) {

        }

    }

    public void NewDay() {
        if (!alive) return;
        food --;
        if (food < 0) alive = false;
    }

    public boolean isAlive() {
        return alive;
    }

    public int getJob() {
        return job;
    }

    public int getStock() {
        return stock;
    }

    public int getFood() {
        return food;
    }

    public double getPrice() {
        return price;
    }

    public double getMoney() {
        return money;
    }
}
