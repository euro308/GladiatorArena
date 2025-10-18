package cz.bendik.gladiatorarena.presentation;

import cz.bendik.gladiatorarena.businesslogic.Arena;
import cz.bendik.gladiatorarena.businesslogic.Gladiator;
import cz.bendik.gladiatorarena.businesslogic.GladiatorBuilder;

import java.util.Scanner;

public class ArenaCLI {
    private final Arena arena;
    private final Scanner scanner;
    private void printMenu() {
        System.out.println("-------- GLADIATOR ARENA CLI --------");
        System.out.println("1. List of gladiators");
        System.out.println("2. Create a new gladiator");
        System.out.println("3. Remove a gladiator");
        System.out.println("4. Fight a gladiator");
        System.out.println("5. Heal a gladiator");
        System.out.println("6. Heal all gladiators");
        System.out.println("7. Exit");
        System.out.println("-------------------------------------");
    }

    public ArenaCLI(Arena arena) {
        this.arena = arena;
        this.scanner = new Scanner(System.in);
    }

    public void menu() {
        int choice = 0;

        while (choice != 7) {
            printMenu();

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    handlePrintGladiators();
                    break;
                case 2:
                    handleCreateGladiator();
                    break;
                case 3:
                    handleRemoveGladiator();
                    break;
                case 4:
                    handleFight();
                    break;
                case 5:
                    handleGladiatorHeal();
                    break;
                case 6:
                    handleGladiatorHealAll();
                    break;
                case 7:
                    handleExit();
                    break;
                default:
                    System.out.println("Invalid input, try again!");
                    break;
            }
        }
    }

    private void handlePrintGladiators() {
        if (!arena.getGladiators().isEmpty()) {
            System.out.println("-------- LIST OF GLADIATORS --------");
            for (Gladiator gladiator : arena.getGladiators()) {
                System.out.println("Gladiator " + gladiator.getId() + " --> name: " + gladiator.getName() + ", HP: " + gladiator.getHp() + ", wins " + gladiator.getWins() + ", loses: " + gladiator.getLoses() + ", win message '" + gladiator.getWinMessage() + "'");
            }
            System.out.println("------------------------------------");
            System.out.println();
        } else {
            System.out.println("No gladiators found!");
        }
    }

    private void handleCreateGladiator() {
        String name = promptForString("What is the name of the gladiator?: ");
        int hp = promptForInt("How much HP does the gladiator have?: ");

        GladiatorBuilder builder = new GladiatorBuilder(hp, name);

        System.out.println("Do you want to add additional info? (y/n)");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("y")) {
            int wins = promptForInt("Wins: ");
            int loses = promptForInt("Loses: ");
            String winMessage = promptForString("Win Message: ");
            int minDamage = promptForInt("Min Damage: ");
            int maxDamage = promptForInt("Max Damage: ");

            builder.wins(wins)
                    .loses(loses)
                    .winMessage(winMessage)
                    .minDamage(minDamage)
                    .maxDamage(maxDamage);
        }

        Gladiator gladiator = builder.build();
        arena.addGladiator(gladiator);
        System.out.println("Gladiator has been created!");
    }

    private void handleRemoveGladiator() {
        int id = promptForInt("What is the ID of the gladiator?: ");

        if (arena.getGladiator(id) != null) {
            arena.removeGladiator(id);
            System.out.println("Gladiator has been removed!");
        } else {
            System.out.println("There is no gladiator with that ID!");
        }
    }

    private void handleFight() {
        int firstId = promptForInt("What is the ID of the first gladiator?: ");
        int secondId = promptForInt("What is the ID of the second gladiator?: ");

        if (firstId == secondId) {
            System.out.println("Gladiators must be different!");
            return;
        }

        if (arena.getGladiator(firstId) == null || arena.getGladiator(secondId) == null) {
            System.out.println("One or both gladiators don't exist!");
            return;
        }

        Gladiator winner = arena.fight(firstId, secondId);
        if (winner == null) {
            System.out.println("Something went wrong, the fight didn't happen!");
            System.out.println("Make sure both the gladiators exist and aren't dead! (their HP is bigger than 0)");
            System.out.println();
        } else {
            if (winner.getWinMessage() != null && !winner.getWinMessage().isEmpty()) {
                System.out.println(winner.getWinMessage());
            }
            printFightResult();
        }
    }

    private void handleGladiatorHeal() {
        int id = promptForInt("What is the ID of the gladiator you want to heal?: ");

        if (arena.getGladiator(id) != null) {
            arena.healGladiator(arena.getGladiator(id));
            System.out.println("Gladiator has been healed!");
        } else {
            System.out.println("There is no gladiator with that ID!");
        }

    }

    private void handleGladiatorHealAll() {
        if (!arena.getGladiators().isEmpty()) {
            arena.healAllGladiators();
            System.out.println("All gladiators have been healed!");
        } else {
            System.out.println("No gladiators found!");
        }
    }

    private void handleExit() {
        System.out.println("Ending programme...");
        System.exit(0);
    }

    private void printFightResult() {
        System.out.println(arena.getLastFightResult());
    }

    private String promptForString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        while (input == null || input.isEmpty()) {
            System.out.print("Invalid input, try again: ");
            input = scanner.nextLine();
        }
        return input;
    }

    private int promptForInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input, try again: ");
            scanner.nextLine();
        }
        int input = scanner.nextInt();
        scanner.nextLine();

        while (input < 0) {
            System.out.print("Value must be 0 or greater, try again: ");
            while (!scanner.hasNextInt()) {
                scanner.nextLine();
            }
            input = scanner.nextInt();
            scanner.nextLine();
        }
        return input;
    }
}
