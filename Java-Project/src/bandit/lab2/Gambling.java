package bandit.lab2;
import java.util.Random;

public abstract class Gambling {
    protected static Random random = new Random();
    private String name;
    private double pricePerRound;
    private double overallProfit;
    private int roundsPlayed;

    public Gambling(String name, double pricePerRound) {
        this.name = name;
        this.pricePerRound = pricePerRound;
        this.overallProfit = 0;
        this.roundsPlayed = 0;
    }

    public String getName() {
        return name;
    }

    public double getPricePerRound() {
        return pricePerRound;
    }

    public double getOverallProfit() {
        return overallProfit;
    }

    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    public double getMeanProfitPerRound() {
        return roundsPlayed > 0 ? overallProfit / roundsPlayed : 0;
    }

    public double play() {
        double win = determineWin();
        overallProfit += (pricePerRound - win);
        roundsPlayed++;
        return win;
    }

    protected abstract double determineWin();
}
