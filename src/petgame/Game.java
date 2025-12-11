package petgame;

import java.util.Scanner;

public class Game {

    private Scanner sc = new Scanner(System.in);
    private Pet pet;
    private int actions = 0;
//bom dia
    public void start() {
        System.out.println("Choose your pet (C = cat, D = dog): ");
        char type = sc.nextLine().charAt(0);

        System.out.println("Choose your pet's name: ");
        String name = sc.nextLine();

        pet = new Pet(name, type);

        gameLoop();
    }

    private void gameLoop() {
        while (pet.isAlive()) {

            pet.printStats();
            showMenu();

            System.out.print("Choose an action: ");
            int action = sc.nextInt();

            if (action == 0) {
                System.out.println("Exiting application...");
                return;
            }

            handleAction(action);
            actions++;

            if (!pet.isAlive()) {
                System.out.println(petName() + " has died. You took " + actions + " actions.");
            }
        }
    }

    private void showMenu() {
        System.out.println("--------------------------------");
        System.out.printf("| %-28s |\n", "Action menu");
        System.out.println("--------------------------------");
        System.out.printf("| %-22s %5s |\n", "Exit application", "0");
        System.out.printf("| %-22s %5s |\n", "Sleep", "1");
        System.out.printf("| %-22s %5s |\n", "Play", "2");
        System.out.printf("| %-22s %5s |\n", "Eat", "3");
        System.out.printf("| %-22s %5s |\n", "Clean", "4");
        System.out.println("--------------------------------");
    }

    private void handleAction(int action) {
        switch (action) {
            case 1 -> pet.sleep();
            case 2 -> pet.play();
            case 3 -> pet.eat();
            case 4 -> pet.clean();
            default -> System.out.println("Invalid option");
        }
    }

    private String petName() {
        return "";
    }
}