import java.util.Scanner;

public class SineSeriesEpsilon {
    private static final String INPUT_ARGUMENT_PROMPT = "Введите x: ";
    private static final String INPUT_EPSILON_PROMPT = "Введите eps (> 0): ";
    private static final String EPSILON_POSITIVE_MESSAGE = "eps должно быть положительным.";
    private static final String OUTPUT_FORMAT =
            "sinr(x, eps) = %.12f, Math.sin(x) = %.12f, итераций = %d, реальная погрешность = %.12e%n";

    private static final int SERIES_POWER_MULTIPLIER = 2;
    private static final int SERIES_ODD_OFFSET = 1;
    private static final double SERIES_SIGN_BASE = -1.0;
    private static final double REAL_ERROR_BASE = 1.0;
    private static final double ZERO_VALUE = 0.0;
    private static final double MINIMUM_EPSILON = 0.0;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_ARGUMENT_PROMPT);
            double argument = scanner.nextDouble();

            System.out.print(INPUT_EPSILON_PROMPT);
            double epsilon = scanner.nextDouble();

            if (epsilon <= MINIMUM_EPSILON) {
                System.out.println(EPSILON_POSITIVE_MESSAGE);
                return;
            }

            SeriesResult result = calculateSeries(argument, epsilon);
            double libraryValue = Math.sin(argument);
            double realError = calculateRealError(result.getValue(), libraryValue);

            System.out.printf(OUTPUT_FORMAT, result.getValue(), libraryValue,
                    result.getIterations(), realError);
        }
    }

    public static double sinr(double argument, double epsilon) {
        return calculateSeries(argument, epsilon).getValue();
    }

    private static SeriesResult calculateSeries(double argument, double epsilon) {
        double sum = ZERO_VALUE;
        int iteration = 0;
        boolean precisionReached = false;

        while (!precisionReached) {
            iteration++;
            double term = computeTerm(argument, iteration);
            sum += term;
            double relativeError = calculateSeriesRelativeError(term, sum);
            if (relativeError < epsilon) {
                precisionReached = true;
            }
        }

        return new SeriesResult(sum, iteration);
    }

    private static double computeTerm(double argument, int termNumber) {
        int power = SERIES_POWER_MULTIPLIER * termNumber - SERIES_ODD_OFFSET;
        double numerator = Math.pow(SERIES_SIGN_BASE, termNumber - 1) * Math.pow(argument, power);
        double denominator = factorial(power);
        return numerator / denominator;
    }

    private static double factorial(int number) {
        double result = 1.0;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }

    private static double calculateSeriesRelativeError(double term, double sum) {
        if (sum == ZERO_VALUE) {
            return Math.abs(term);
        }

        return Math.abs(term) / Math.abs(sum);
    }

    private static double calculateRealError(double seriesValue, double libraryValue) {
        if (libraryValue == ZERO_VALUE) {
            return Math.abs(seriesValue - libraryValue);
        }

        return Math.abs(REAL_ERROR_BASE - seriesValue / libraryValue);
    }

    private static final class SeriesResult {
        private final double value;
        private final int iterations;

        private SeriesResult(double value, int iterations) {
            this.value = value;
            this.iterations = iterations;
        }

        private double getValue() {
            return value;
        }

        private int getIterations() {
            return iterations;
        }
    }
}