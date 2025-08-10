package bandit.lab2;

import java.util.Scanner;

public class MultiBanditApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MultiBandit multiBandit = new MultiBandit(7);
        MultiBanditSolver solver = new MultiBanditSolver(multiBandit);

        System.out.println("Gambling: Multi-armed bandit (" +
                multiBandit.getNumberBandits() + " bandits)");
        System.out.printf("Price: %.2f EUR%n", multiBandit.getPricePerRound());

        System.out.print("How many rounds would you like to play? ");
        int rounds = scanner.nextInt();

        System.out.print("Enter epsilon in [0,100] percent (typical value: 15) " +
                "or any other number for random strategy: ");
        double epsilonInput = scanner.nextDouble();

        boolean useGreedy = (epsilonInput >= 0 && epsilonInput <= 100);
        if (useGreedy) {
            solver.setGreedyEpsilon(epsilonInput / 100.0);
        }

        System.out.println("Round | Bandit | Win [EUR] | Net [EUR]");
        System.out.println("======================================");

        double net = 0;
        for (int i = 1; i <= rounds; i++) {
            int banditIndex;
            if (useGreedy) {
                banditIndex = solver.chooseGreedy();
            } else {
                banditIndex = solver.chooseRandom();
            }

            double win = multiBandit.play(banditIndex);
            double profit = multiBandit.getPricePerRound() - win;
            solver.addBanditResponse(banditIndex, win - multiBandit.getPricePerRound());

            net += profit;
            System.out.printf("%5d | %6d | %9.2f | %9.2f%n",
                    i, banditIndex + 1, win, net);
        }

        System.out.println("\nApplied strategy: " +
                (useGreedy ? "epsilon-greedy (epsilon = " + solver.getEpsilon() + ")" : "random"));
        System.out.println("Multi-armed bandit's statistics:");
        System.out.println("Rounds: " + multiBandit.getRoundsPlayed());
        System.out.printf("Profit: %.2f (%.2f EUR/round)%n",
                multiBandit.getOverallProfit(),
                multiBandit.getMeanProfitPerRound());

        scanner.close();
    }
}