package bandit.lab2;

public class Bandit extends Gambling {
    private double averageWin;
    private double stdDevWin;

    public Bandit(String name, double pricePerRound, double averageWin, double stdDevWin) {
        super(name, pricePerRound);
        this.averageWin = averageWin;
        this.stdDevWin = stdDevWin;
    }

    public Bandit(double pricePerRound, double averageWin, double stdDevWin) {
        this("Bandit", pricePerRound, averageWin, stdDevWin);
    }

    @Override
    protected double determineWin() {
        double win = random.nextGaussian() * stdDevWin + averageWin;
        win = Math.round(win * 10) / 10.0;
        return Math.max(win, 0);
    }
}
