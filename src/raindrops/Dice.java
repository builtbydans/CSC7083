package raindrops;

import java.util.Random;

public class Dice {

    private int lastRoll1;
    private int lastRoll2;
    private Random random;

    public Dice() {
        this.random = new Random();
    }

    public void roll() {
        lastRoll1 = random.nextInt(6) + 1;
        lastRoll2 = random.nextInt(6) + 1;
    }

    public int getLastRoll1() {
        return lastRoll1;
    }

    public int getLastRoll2() {
        return lastRoll2;
    }

    public int getTotal() {
        return lastRoll1 + lastRoll2;
    }

    public String getRollSummary() {
        return "You rolled a " + lastRoll1 + " and a " + lastRoll2 +
               " (Total: " + getTotal() + ")";
    }
}