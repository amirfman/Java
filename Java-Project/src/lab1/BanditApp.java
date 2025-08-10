package lab1;

import java.util.Scanner;

public class BanditApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize Bandit with given parameters
        Bandit bandit = new Bandit("One-armed bandit", 1.0, 1.0, 1.0);

        System.out.println("Gambling: " + bandit.getName());
        System.out.printf("Price: %.2f EUR%n", bandit.getPricePerRound());
        System.out.print("How many rounds would you like to play? ");
        int rounds = scanner.nextInt();

        System.out.println("Round | Win [EUR] | Net [EUR]");
        System.out.println("==============================");

        double net = 0;
        for (int i = 1; i <= rounds; i++) {
            double win = bandit.play();
            net += (bandit.getPricePerRound() - win); // Casino's net
            System.out.printf("%5d | %9.2f | %9.2f%n", i, win, net);
        }

        System.out.println("\n" + bandit.getName() + "'s statistics:");
        System.out.println("Rounds: " + bandit.getRoundsPlayed());
        System.out.printf("Profit: %.2f (%.2f EUR/round)%n",
                bandit.getOverallProfit(),
                bandit.getMeanProfitPerRound());

        scanner.close();
    }
}