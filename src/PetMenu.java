import java.util.List;
import java.util.Scanner;

public class PetMenu {

    // Keeps running until the user chooses to quit
    public static void run(Scanner input, User user) {
        List<Pet> pets = user.getPets();
        Pet pet = pets.get(pets.size()-1);
        boolean running = true;

        while (running) {
            showStatus(pet);
            System.out.println("1) Feed");
            System.out.println("2) Play");
            System.out.println("3) Sleep");
            System.out.println("4) Do something special");
            System.out.println("5) Print your pet's information");
            if (pets.size() > 1) {
                System.out.println("6) Switch pet");
            }
            System.out.println("0) Quit");
            System.out.print("Choice: ");

            int choice = input.nextInt();
            System.out.println();

            switch (choice) {
                case 1:  pet.feed();  break;
                case 2:  pet.play();  break;
                case 3:  pet.sleep(); break;
                case 4:  pet.specialAction(); break;
                case 5:  System.out.println(pet.petInfo()); break;
                case 6:  pet = choosePet(input, pets); break;
                case 0:
                    running = false;
                    System.out.println("See you next time! " + pet.getName() + " will miss you.");
                    break;
                default:
                    System.out.println("Please pick one of the options.");
            }

            // warnings after the action
            if (running && pet.getHunger() >= 8) {
                System.out.println(pet.getName() + " is really hungry! Try feeding them.");
            }
            if (running && pet.getEnergy() <= 2) {
                System.out.println(pet.getName() + " is exhausted. Time for a nap!");
            }
            System.out.println();
        }
    }

    // Shows the pet's current stats with little bars
    private static void showStatus(Pet pet) {
        System.out.println("=== " + pet.getName() + " ===");
        System.out.println("Hunger: [" + bar(pet.getHunger()) + "] " + pet.getHunger() + "/10");
        System.out.println("Energy: [" + bar(pet.getEnergy()) + "] " + pet.getEnergy() + "/10");
    }

    // 6 out of 10 -> "######----"
    private static String bar(int value) {
        return "#".repeat(value) + "-".repeat(10 - value);
    }

    // Lets the user pick which pet to interact with
    private static Pet choosePet(Scanner input, List<Pet> pets) {
        System.out.println("Which pet?");
        for (int i = 0; i < pets.size(); i++) {
            System.out.println((i + 1) + ") " + pets.get(i).getName());
        }
        System.out.print("Choice: ");
        return pets.get(input.nextInt() - 1);
    }
}
