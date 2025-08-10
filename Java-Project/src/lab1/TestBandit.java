package lab1;

import org.junit.Assert;
import org.junit.Test;
import static org.junit.Assert.*;

public class TestBandit {
    private static final double DELTA = 0.001;

    @Test
    public void testConstructorAndGetters() {
        Bandit bandit = new Bandit("Test Bandit", 1.5, 1.2, 0.5);

        Assert.assertEquals("Test Bandit", bandit.getName());
        Assert.assertEquals(1.5, bandit.getPricePerRound(), DELTA);
        Assert.assertEquals(0, bandit.getRoundsPlayed());
        Assert.assertEquals(0, bandit.getOverallProfit(), DELTA);
        Assert.assertEquals(0, bandit.getMeanProfitPerRound(), DELTA);
    }

    @Test
    public void testPlayUpdatesStats() {
        Bandit bandit = new Bandit("Test Bandit", 1.0, 1.0, 0.1);

        bandit.play();
        Assert.assertEquals(1, bandit.getRoundsPlayed());

        // Profit could be positive or negative depending on the win
        double profit = bandit.getOverallProfit();
        assertTrue(profit != 0);
    }

    @Test
    public void testDetermineWin() {
        Bandit bandit = new Bandit("Test Bandit", 1.0, 1.0, 0.1);

        // Test multiple times to check rounding and non-negative
        for (int i = 0; i < 100; i++) {
            double win = bandit.play();
            assertTrue(win >= 0);
            assertEquals(win, Math.round(win * 10) / 10.0, DELTA);
        }
    }

    @Test
    public void testMeanProfitCalculation() {
        Bandit bandit = new Bandit("Test Bandit", 1.0, 1.0, 0.1);

        // Play 10 rounds
        for (int i = 0; i < 10; i++) {
            bandit.play();
        }

        double expectedMean = bandit.getOverallProfit() / 10;
        Assert.assertEquals(expectedMean, bandit.getMeanProfitPerRound(), DELTA);
    }
}