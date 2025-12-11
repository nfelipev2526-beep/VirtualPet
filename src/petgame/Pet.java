package petgame;

public class Pet {

    private String name;
    private char type;
    private int energy;
    private int hygiene;
    private int weight;
    private int mood;
    private boolean alive = true;

    public Pet(String name, char type) {
        this.name = name;
        this.type = type;

        // Valors aleatoris entre 40 i 60
        this.energy = (int)(Math.random() * 21) + 40;
        this.hygiene = (int)(Math.random() * 21) + 40;
        this.weight = (int)(Math.random() * 21) + 40;
        this.mood = (int)(Math.random() * 21) + 40;
    }

    public void sleep() {
        if (type == 'D' || type == 'd') {
            energy += 25;
            mood += 10;
        } else {
            energy += 20;
            mood += 10;
        }
        checkAlive();
    }

    public void play() {
        energy -= 20;
        mood += 20;
        checkAlive();
    }

    public void eat() {
        energy += 10;
        hygiene -= 15;
        weight += 10;
        checkAlive();
    }

    public void clean() {
        if (type == 'D' || type == 'd') {
            energy -= 10;
            hygiene += 25;
            mood -= 15;
        } else {
            energy -= 5;
            hygiene += 25;
            mood += 5;
        }
        checkAlive();
    }

    public boolean isAlive() {
        return alive;
    }

    private void checkAlive() {
        if (energy <= 0 || hygiene <= 0 || mood <= 0 || weight <= 0 ||
                energy > 100 || hygiene > 100 || mood > 100 || weight > 100) {
            alive = false;
        }
    }

    public void printStats() {
        System.out.println("--------------------------------");
        System.out.printf("| %-28s |\n", name);
        System.out.println("--------------------------------");
        System.out.printf("| %-22s %5d |\n", "Energy", energy);
        System.out.printf("| %-22s %5d |\n", "Hygiene", hygiene);
        System.out.printf("| %-22s %5d |\n", "Weight", weight);
        System.out.printf("| %-22s %5d |\n", "Mood", mood);
        System.out.println("--------------------------------");
    }
}