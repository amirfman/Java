package bandit.lab2;

import java.util.Scanner;

public class WheelApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Example wheel with 30 fields: 15x0, 10x1, 4x2, 1x5
        int[] fields = {15, 10, 4, 1};
        double[] wins = {0, 1, 2, 5};
        WheelOfFortune wheel = new WheelOfFortune(1.0, fields, wins);

        System.out.println("Gambling: " + wheel.getName());
        System.out.printf("Price: %.2f EUR%n", wheel.getPricePerRound());
        System.out.println("Fields: " + wheel.getNumberFields());

        System.out.print("How many rounds would you like to play? ");
        int rounds = scanner.nextInt();

        System.out.println("Round | Win [EUR] | Net [EUR]");
        System.out.println("==============================");

        double net = 0;
        for (int i = 1; i <= rounds; i++) {
            double win = wheel.play();
            net += (wheel.getPricePerRound() - win);
            System.out.printf("%5d | %9.2f | %9.2f%n", i, win, net);
        }

        System.out.println("\n" + wheel.getName() + "'s statistics:");
        System.out.println("Rounds: " + wheel.getRoundsPlayed());
        System.out.printf("Profit: %.2f (%.2f EUR/round)%n",
                wheel.getOverallProfit(),
                wheel.getMeanProfitPerRound());

        scanner.close();
    }
}