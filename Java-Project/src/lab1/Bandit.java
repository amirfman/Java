package lab1;

import java.util.Random;

public class Bandit {
    private String name;
    private double pricePerRound;
    private double averageWin;
    private double stdDevWin;
    private double overallProfit;
    private int roundsPlayed;
    private static Random random = new Random();

    public Bandit(String name, double pricePerRound, double averageWin, double stdDevWin) {
        this.name = name;
        this.pricePerRound = pricePerRound;
        this.averageWin = averageWin;
        this.stdDevWin = stdDevWin;
        this.overallProfit = 0;
        this.roundsPlayed = 0;
    }

    private double determineWin() {
        double win = random.nextGaussian() * stdDevWin + averageWin;
        win = Math.round(win * 10) / 10.0; // Round to nearest 0.1
        return Math.max(win, 0); // Ensure non-negative
    }

    public double play() {
        double win = determineWin();
        overallProfit += (pricePerRound - win); // Casino's profit
        roundsPlayed++;
        return win;
    }

    // Getters
    public String getName() { return name; }
    public double getPricePerRound() { return pricePerRound; }
    public double getOverallProfit() { return overallProfit; }
    public int getRoundsPlayed() { return roundsPlayed; }
    public double getMeanProfitPerRound() {
        return roundsPlayed > 0 ? overallProfit / roundsPlayed : 0;
    }
}