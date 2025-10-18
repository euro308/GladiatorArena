package cz.bendik.gladiatorarena.businesslogic;

public class Gladiator {
    private final int id;
    private int hp;
    private final int maxHp;
    private final String name;

    private int wins;
    private int loses;
    private final String winMessage;
    private final int minDamage;
    private final int maxDamage;

    public Gladiator(int id, int hp, String name, int wins, int loses, String winMessage, int minDamage, int maxDamage) {
        this.id = id;
        this.hp = hp;
        this.maxHp = hp;
        this.name = name;
        this.wins = wins;
        this.loses = loses;
        this.winMessage = winMessage;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
    }

    public int getId() {
        return id;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLoses() {
        return loses;
    }

    public String getWinMessage() {
        return winMessage;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setLoses(int loses) {
        this.loses = loses;
    }
}
