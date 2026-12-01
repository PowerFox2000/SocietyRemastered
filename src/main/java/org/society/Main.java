package org.society;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        ArrayList<Person> population = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        for (int i = 0; i < 25; i++) {
            population.add(new Person(random.nextInt(3), i));
        }

        int day = 0;

        while (true) {
            scanner.nextLine();
            System.out.println("\n\n\n\n\n\n");
            int amountAlive = 0;
            for (Person person : population) {
                if (person.isAlive()) amountAlive ++;
            }

            System.out.println("Day: " + day + " - Population: " + amountAlive);
            for (Person person : population) {
                person.Update(population);
            }
            day ++;
        }


    }
}