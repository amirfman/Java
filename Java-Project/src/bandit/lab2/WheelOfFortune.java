package bandit.lab2;

public class WheelOfFortune extends Gambling {
    private int numberFields;
    private double[] categoryWins;
    private double[] categoryChances;

    public WheelOfFortune(double pricePerRound, int[] categoryNumberFields, double[] categoryWins) {
        super("Wheel of Fortune", pricePerRound);

        // Calculate total number of fields
        this.numberFields = 0;
        for (int fields : categoryNumberFields) {
            this.numberFields += fields;
        }

        this.categoryWins = categoryWins;

        // Calculate probabilities for each category
        this.categoryChances = new double[categoryNumberFields.length];
        for (int i = 0; i < categoryNumberFields.length; i++) {
            categoryChances[i] = categoryNumberFields[i] / (double) numberFields;
        }
    }

    public int getNumberFields() {
        return numberFields;
    }

    @Override
    protected double determineWin() {
        double spin = random.nextDouble();
        double cumulativeProbability = 0;

        for (int i = 0; i < categoryChances.length; i++) {
            cumulativeProbability += categoryChances[i];
            if (spin <= cumulativeProbability) {
                return categoryWins[i];
            }
        }

        return 0; // Default if no category matched
    }
}
