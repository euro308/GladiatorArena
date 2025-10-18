package cz.bendik.gladiatorarena.businesslogic;

public class GladiatorBuilder {
    private final int hp;
    private final String name;
    private static int id = 0;

    private int wins = 0;
    private int loses = 0;
    private String winMessage = null;
    private int minDamage = 0;
    private int maxDamage = 100;

    public GladiatorBuilder(int hp, String name) {
        this.hp = hp;
        this.name = name;
    }

    public GladiatorBuilder wins(int wins) {
        this.wins = wins;
        return this;
    }

    public GladiatorBuilder loses(int loses) {
        this.loses = loses;
        return this;
    }

    public GladiatorBuilder winMessage(String winMessage) {
        this.winMessage = winMessage;
        return this;
    }

    public GladiatorBuilder minDamage(int minDamage) {
        this.minDamage = minDamage;
        return this;
    }

    public GladiatorBuilder maxDamage(int maxDamage) {
        this.maxDamage = maxDamage;
        return this;
    }

    public Gladiator build() {
        int gladiatorId = id++;
        return new Gladiator(gladiatorId, hp, name, wins, loses, winMessage, minDamage, maxDamage);
    }
}
