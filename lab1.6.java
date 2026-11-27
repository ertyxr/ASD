public class SineSeriesOverloads {
    private static final String EPSILON_RESULT_FORMAT = "sinr(x, eps) = %.12f%n";
    private static final String PARTIAL_SUM_FORMAT = "sinr(x, n) = %.12f%n";
    private static final String DETAILED_RESULT_FORMAT = "sinr(x, eps, n) = %.12f, последний член = %d%n";

    private static final int SERIES_POWER_MULTIPLIER = 2;
    private static final int SERIES_ODD_OFFSET = 1;
    private static final double SERIES_SIGN_BASE = -1.0;
    private static final int LAST_TERM_HOLDER_SIZE = 1;
    private static final double ZERO_VALUE = 0.0;

    public static void main(String[] arguments) {
        double argument = 0.5;
        double epsilon = 1e-6;
        int termCount = 5;

        double epsilonResult = sinr(argument, epsilon);
        System.out.printf(EPSILON_RESULT_FORMAT, epsilonResult);

        double partialResult = sinr(argument, termCount);
        System.out.printf(PARTIAL_SUM_FORMAT, partialResult);

        int[] lastTermNumber = new int[LAST_TERM_HOLDER_SIZE];
        double detailedResult = sinr(argument, epsilon, lastTermNumber);
        System.out.printf(DETAILED_RESULT_FORMAT, detailedResult, lastTermNumber[0]);
    }

    public static double sinr(double argument, double epsilon) {
        double sum = ZERO_VALUE;
        int termNumber = 0;
        boolean precisionReached = false;

        while (!precisionReached) {
            termNumber++;
            double term = computeTerm(argument, termNumber);
            sum += term;
            double relativeError = calculateSeriesRelativeError(term, sum);
            if (relativeError < epsilon) {
                precisionReached = true;
            }
        }

        return sum;
    }

    public static double sinr(double argument, int termCount) {
        double sum = ZERO_VALUE;

        for (int termNumber = 1; termNumber <= termCount; termNumber++) {
            sum += computeTerm(argument, termNumber);
        }

        return sum;
    }

    public static double sinr(double argument, double epsilon, int[] lastTermNumber) {
        double sum = ZERO_VALUE;
        int termNumber = 0;
        boolean precisionReached = false;

        while (!precisionReached) {
            termNumber++;
            double term = computeTerm(argument, termNumber);
            sum += term;
            double relativeError = calculateSeriesRelativeError(term, sum);
            if (relativeError < epsilon) {
                precisionReached = true;
            }
        }

        lastTermNumber[0] = termNumber;
        return sum;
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
}