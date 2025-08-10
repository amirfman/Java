package bandit.lab2;

public class MultiBandit {
    private Bandit[] bandits;

    public MultiBandit(int numberBandits) {
        this.bandits = new Bandit[numberBandits];

        // Determine which bandit will be profitable (random index)
        int profitableIndex = (int) (Math.random() * numberBandits);

        for (int i = 0; i < numberBandits; i++) {
            if (i == profitableIndex) {
                // Profitable bandit: μ between 1.1 and 1.3
                double averageWin = 1.1 + Math.random() * 0.2;
                bandits[i] = new Bandit(1.0, averageWin, 1.0);
            } else {
                // Losing bandit: μ between 0.5 and 0.8
                double averageWin = 0.5 + Math.random() * 0.3;
                bandits[i] = new Bandit(1.0, averageWin, 1.0);
            }
        }
    }

    public int getNumberBandits() {
        return bandits.length;
    }

    public double getPricePerRound() {
        return 1.0; // Fixed price for all bandits
    }

    public double getOverallProfit() {
        double total = 0;
        for (Bandit bandit : bandits) {
            total += bandit.getOverallProfit();
        }
        return total;
    }

    public double getMeanProfitPerRound() {
        int totalRounds = getRoundsPlayed();
        return totalRounds > 0 ? getOverallProfit() / totalRounds : 0;
    }

    public int getRoundsPlayed() {
        int total = 0;
        for (Bandit bandit : bandits) {
            total += bandit.getRoundsPlayed();
        }
        return total;
    }

    public double play(int banditIndex) {
        return bandits[banditIndex].play();
    }
}
