import java.util.Arrays;

public class ex4 {
    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        Arrays.stream(balances).forEach(value -> {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid balance");
            }
        });

        return balances;
    }

    public static void main(String[] args) {
        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(1000, factors);

        System.out.println(Arrays.toString(result));
    }
}