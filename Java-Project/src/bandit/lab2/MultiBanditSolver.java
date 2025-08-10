package bandit.lab2;

import java.util.Random;

public class MultiBanditSolver {
    private Random random;
    private MultiBandit bandits;
    private int[] counts;
    private double[] wins;
    private double epsilon;

    public MultiBanditSolver(MultiBandit bandits) {
        this.random = new Random();
        this.bandits = bandits;
        this.counts = new int[bandits.getNumberBandits()];
        this.wins = new double[bandits.getNumberBandits()];
        this.epsilon = 0.15; // Default epsilon
    }

    public void setGreedyEpsilon(double epsilon) {
        this.epsilon = epsilon;
    }

    public double getEpsilon() {
        return epsilon;
    }

    public void addBanditResponse(int banditIndex, double win) {
        counts[banditIndex]++;
        wins[banditIndex] += win;
    }

    public double getAverageWin(int banditIndex) {
        return counts[banditIndex] > 0 ? wins[banditIndex] / counts[banditIndex] : 0;
    }

    public int chooseRandom() {
        return random.nextInt(bandits.getNumberBandits());
    }

    public int chooseGreedy() {
        if (random.nextDouble() < epsilon) {
            return chooseRandom();
        } else {
            // Find bandit with highest average win
            int bestBandit = 0;
            double maxAvg = getAverageWin(0);

            for (int i = 1; i < bandits.getNumberBandits(); i++) {
                double currentAvg = getAverageWin(i);
                if (currentAvg > maxAvg) {
                    maxAvg = currentAvg;
                    bestBandit = i;
                }
            }

            return bestBandit;
        }
    }
}