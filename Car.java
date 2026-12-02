// NAME: YOGADHARSHINI S, REG.NO: 2117250020524

package four;

import java.util.Scanner;

public class Car {

    String model;
    String color;

    public void start() {
        System.out.println(model + "(" + color + ") has started");
    }

    public void stop() {
        System.out.println(model + "(" + color + ") has stopped");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of cars:");
        int n = sc.nextInt();

        sc.nextLine();

        Car[] cars = new Car[n];

        // Creating objects
        for (int i = 0; i < n; i++) {

            cars[i] = new Car();

            System.out.println("Enter model for car " + (i + 1) + ":");
            cars[i].model = sc.nextLine();

            if (cars[i].model.isEmpty()) {
                cars[i].model = null;
            }

            System.out.println("Enter color for car " + (i + 1) + ":");
            cars[i].color = sc.nextLine();

            if (cars[i].color.isEmpty()) {
                cars[i].color = null;
            }
        }

        // Starting and stopping all cars
        System.out.println("\nCar status:");

        for (int i = 0; i < n; i++) {

            cars[i].start();
            
            
        }

        // Modify a car
        System.out.println("\nDo you want to modify car? (yes/no)");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {

            System.out.println("Enter car number:");
            int carNumber = sc.nextInt();

            sc.nextLine();

            int index = carNumber - 1;

            if (index >= 0 && index < n) {

                System.out.println("Enter new model:");
                cars[index].model = sc.nextLine();

                if (cars[index].model.isEmpty()) {
                    cars[index].model = null;
                }

                System.out.println("Enter new color:");
                cars[index].color = sc.nextLine();

                if (cars[index].color.isEmpty()) {
                    cars[index].color = null;
                }

                // Call start and stop again after modification
                cars[index].start();

            } else {

                System.out.println("Invalid car number.");
            }
        }

        // Student details at the end
        System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("----------------------------");

        sc.close();
    }
}
