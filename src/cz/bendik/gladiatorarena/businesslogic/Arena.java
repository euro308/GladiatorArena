package cz.bendik.gladiatorarena.businesslogic;

import cz.bendik.gladiatorarena.data.TxtSaveLoader;

// import java.io.*;
import java.util.ArrayList;
import java.util.Random;

public class Arena {
    private final Random random = new Random();
    private final ArrayList<Gladiator> gladiators = new ArrayList<>();

    public Gladiator fight(int firstID, int secondID) {
        Gladiator gladiator1 = getGladiator(firstID);
        Gladiator gladiator2 = getGladiator(secondID);

        if (gladiator1 == null || gladiator2 == null) {
            return null;
        }

        if (gladiator1.getHp() <= 0 || gladiator2.getHp() <= 0) {
            return null;
        }

        int starter = random.nextInt(2); // 0 is Gladiator 1, 1 is Gladiator 2

        while (gladiator1.getHp() > 0 && gladiator2.getHp() > 0) {
            System.out.println("B");
            if (starter % 2 == 0) {
                System.out.println("First attacks");
                int damage = random.nextInt(gladiator1.getMaxDamage() - gladiator1.getMinDamage() + 1) + gladiator1.getMinDamage();
                gladiator2.setHp(gladiator2.getHp() - damage);
            } else {
                System.out.println("Second attacks");
                int damage = random.nextInt(gladiator2.getMaxDamage() - gladiator2.getMinDamage() + 1) + gladiator2.getMinDamage();
                gladiator1.setHp(gladiator1.getHp() - damage);
            }
            starter = random.nextInt(2);
        }

        if (gladiator1.getHp() <= 0) {
            gladiator1.setLoses(gladiator1.getLoses() + 1);
            gladiator2.setWins(gladiator2.getWins() + 1);
            gladiator1.setHp(0);
            System.out.println("Second won");
            saveFight(gladiator2, gladiator1);
            return gladiator2;
        }
        if (gladiator2.getHp() <= 0) {
            gladiator2.setLoses(gladiator2.getLoses() + 1);
            gladiator1.setWins(gladiator1.getWins() + 1);
            gladiator2.setHp(0);
            System.out.println("First won");
            saveFight(gladiator1, gladiator2);
            return gladiator1;
        }
        return null;
    }
/*
PRO VYUŽITÍ BEZ TxtSaveLoader
    public void saveFight(Gladiator winner, Gladiator loser) {
        String textToSave = "Fight between " + winner.getName() + " (ID " + winner.getId() + ") and " + loser.getName() + " (ID " + loser.getId() + "): " + winner.getName() + " won with " + winner.getHp() + " remaining HP, " + loser.getName() + " lost. Current win/lose ratio: " + winner.getName() + ": " + winner.getWins() + "/" + winner.getLoses() + ", " + loser.getName() + ": " + loser.getWins() + "/" + loser.getLoses();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(saveFile, true))) {
            writer.write(textToSave);
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getLastFightResult() {
        if (!saveFile.exists()) {
            return "No saved data";
        }

        String lastLine = null;
        String line;
        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {
            while ((line = reader.readLine()) != null) {
                lastLine = line;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return lastLine == null ? "No saved data" : lastLine;
    }
 */

    public void saveFight(Gladiator winner, Gladiator loser) {
        TxtSaveLoader.save(winner, loser);
    }

    public String getLastFightResult() {
        return TxtSaveLoader.loadLastFight();
    }

    public void addGladiator(Gladiator gladiator) {
        gladiators.add(gladiator);
    }

    public void removeGladiator(int id) {
        gladiators.removeIf(gladiator -> gladiator.getId() == id);
    }

    public Gladiator getGladiator(int id) {
        for (Gladiator gladiator : gladiators) {
            if (gladiator.getId() == id) {
                return gladiator;
            }
        }
        return null;
    }

    public ArrayList<Gladiator> getGladiators() {
        return gladiators;
    }

    public void healGladiator(Gladiator gladiator) {
        gladiator.setHp(gladiator.getMaxHp());
    }

    public void healAllGladiators() {
        for (Gladiator gladiator : gladiators) {
            healGladiator(gladiator);
        }
    }
}