package org.society;

import java.util.ArrayList;
import java.util.Random;

public class Person {

    private final Random random = new Random();
    private final static ArrayList<String> NAMES;
    private final static ArrayList<String> JOB_NAMES;

    static {
        NAMES = new ArrayList<>();
        NAMES.add("Kenza");
        NAMES.add("Tom");
        NAMES.add("Hector");
        NAMES.add("Daniel");
        NAMES.add("Claude");
        NAMES.add("Alix");
        NAMES.add("Alex");
        NAMES.add("George");
        NAMES.add("Sam");
        NAMES.add("Samuel");
        NAMES.add("Greg");
        NAMES.add("Nathan");
        NAMES.add("David");
        NAMES.add("Lucas");
        NAMES.add("Adam");
        NAMES.add("Emilie");
        NAMES.add("Boris");
        NAMES.add("Florent");
        NAMES.add("Nikola");
        NAMES.add("Sebastien");
        NAMES.add("Lucien");
        NAMES.add("Lucia");
        NAMES.add("Julia");
        NAMES.add("Louis");
        NAMES.add("Thomas");
        NAMES.add("Albert");
        NAMES.add("John");
        NAMES.add("Nils");
        NAMES.add("Eray");
        NAMES.add("Aurele");
        NAMES.add("Pierre");

        JOB_NAMES = new ArrayList<>();
        JOB_NAMES.add("Farmer");
        JOB_NAMES.add("Wheat maker");
        JOB_NAMES.add("Bakery Worker");
    }

    private double money;
    private double price;
    private int food;
    private double stock;
    private final int job;
    private boolean alive;
    private final int nameNumber;

    public Person(int job, int nameNumber) {
        this.nameNumber = nameNumber;
        money = random.nextInt(100);
        price = random.nextDouble(0.2500, 1.7501);
        food = 20;
        stock = 2;
        this.job = job;
        alive = true;

    }

    public void Bought(double stockSold) {
        money += price;
        stock -= stockSold;
    }

    private void spend(double stockIncrease, double moneySpent) {
        stock += stockIncrease;
        money -= moneySpent;
    }

    private boolean buyFrom(ArrayList<Person> population) {
        ArrayList<Person> foundPeople = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            Person person = population.get(random.nextInt(population.size()));
            if (!person.isAlive()) continue;
            if (person.equals(this)) continue;
            if (person.getJob() != job -1) continue;
            foundPeople.add(person);
        }

        //System.out.println("Available options: " + foundPeople);
        double minPrice = 2;
        Person person = null;
        for (Person foundPerson : foundPeople) {
            if (foundPerson.getPrice() < minPrice) {
                person = foundPerson;
            }
        }

        if (person == null) return false;

        double minStock = 1.0;
        if (job == 2) minStock = 2.0;
        if (money > person.getPrice() && person.getStock() > minStock) {
            person.Bought(minStock);
            spend(minStock, person.getPrice());
            return true;
        }
        return false;
    }

    private boolean buyFood(ArrayList<Person> population) {
        ArrayList<Person> foundPeople = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            Person person = population.get(random.nextInt(population.size()));
            if (!person.isAlive()) continue;
            if (person.equals(this)) continue;
            if (person.getJob() !=  2) continue;
            foundPeople.add(person);
        }

        double minPrice = 2;
        Person person = null;
        //System.out.println("Available options: " + foundPeople);
        for (Person foundPerson : foundPeople) {
            if (foundPerson.getPrice() < minPrice) {
                person = foundPerson;
            }
        }

        if (person == null) return false;

        double minStock = 5.0;
        if (money > person.getPrice() * 5 && person.getStock() > minStock) {
            food += 5;
            money -= person.getPrice() * 5;
            person.Bought(5);
            return true;
        }
        return false;
    }

    public void Update(ArrayList<Person> population) {
        if (!alive) return;
        food --;

        System.out.println("----- " + NAMES.get(nameNumber) + " [" + JOB_NAMES.get(job) + " | " + money + " | " + food + " | " + stock +  "] ---------");

        if (job == 0) {
            stock += random.nextDouble(1.51);
        } else {
            if (stock < 6) {
                if (buyFrom(population)) {
                    System.out.println(NAMES.get(nameNumber) + " was able to buy stock. :D");
                } else {
                    System.out.println(NAMES.get(nameNumber) + " wasn't able to buy stock. :(");
                }
            }
        }

        if (food < 30) {
            if (buyFood(population)) {
                System.out.println(NAMES.get(nameNumber) + " was able to buy food. :D");
            } else {
                System.out.println(NAMES.get(nameNumber) + " wasn't able to buy food. :(");
            }
        }

        if (food < 0) {
            System.out.println(NAMES.get(nameNumber) + " ran out of food");
            alive = false;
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

    public double getStock() {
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
