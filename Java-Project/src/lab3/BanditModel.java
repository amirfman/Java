package lab3;

import bandit.lab2.MultiBandit;
import bandit.lab2.MultiBanditSolver;

public class BanditModel {
    private MultiBandit multiBandit;
    private MultiBanditSolver solver;
    private double money;
    private int roundsPlayed;
    private int[] playCounts;
    private double[] moneyHistory;
    private boolean useGreedy;
    private double epsilon = 0.15;

    public BanditModel() {
        reset();
    }

    public void reset() {
        this.multiBandit = new MultiBandit(7);
        this.solver = new MultiBanditSolver(multiBandit);
        this.money = 10.0;
        this.roundsPlayed = 0;
        this.playCounts = new int[7];
        this.moneyHistory = new double[1];
        this.moneyHistory[0] = money;
    }

    public void playRound() {
        int banditIndex = useGreedy ? solver.chooseGreedy() : solver.chooseRandom();
        double win = multiBandit.play(banditIndex);
        double profit = win - multiBandit.getPricePerRound();

        money += (win - multiBandit.getPricePerRound());
        roundsPlayed++;
        playCounts[banditIndex]++;

        solver.addBanditResponse(banditIndex, win - multiBandit.getPricePerRound());

        // Update money history
        double[] newHistory = new double[moneyHistory.length + 1];
        System.arraycopy(moneyHistory, 0, newHistory, 0, moneyHistory.length);
        newHistory[newHistory.length - 1] = money;
        moneyHistory = newHistory;
    }

    public void playRounds(int count) {
        for (int i = 0; i < count; i++) {
            playRound();
        }
    }

    public void setUseGreedy(boolean useGreedy) {
        this.useGreedy = useGreedy;
    }

    public void setEpsilon(double epsilon) {
        this.epsilon = epsilon;
        solver.setGreedyEpsilon(epsilon);
    }

    // Getters
    public double getMoney() { return money; }
    public int getRoundsPlayed() { return roundsPlayed; }
    public int[] getPlayCounts() { return playCounts; }
    public double[] getMoneyHistory() { return moneyHistory; }
    public boolean isUseGreedy() { return useGreedy; }
    public double getEpsilon() { return epsilon; }
}
