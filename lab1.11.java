import java.util.Scanner;

public class HolderNormCalculator {
    private static final String INPUT_EXPONENT_PROMPT =
            "Введите p (0 — норма Чебышева, p >= 1 — норма Гельдера): ";
    private static final String INPUT_SIZE_PROMPT = "Введите размерность вектора: ";
    private static final String INPUT_VECTOR_PROMPT = "Введите компоненты вектора через пробел:";
    private static final String OUTPUT_FORMAT = "Норма вектора = %.6f%n";

    private static final String INVALID_EXPONENT_MESSAGE =
            "Параметр p должен быть равен 0 или быть не меньше 1.";
    private static final String INVALID_VECTOR_MESSAGE =
            "Размерность вектора должна быть положительной и совпадать с длиной массива.";

    private static final double CHEBYSHEV_EXPONENT = 0.0;
    private static final double MINIMUM_HOLDER_EXPONENT = 1.0;
    private static final double POWER_UNIT = 1.0;
    private static final double ZERO_VALUE = 0.0;
    private static final int MINIMUM_VECTOR_SIZE = 1;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_EXPONENT_PROMPT);
            double exponent = scanner.nextDouble();

            System.out.print(INPUT_SIZE_PROMPT);
            int vectorSize = scanner.nextInt();

            if (vectorSize < MINIMUM_VECTOR_SIZE) {
                System.out.println(INVALID_VECTOR_MESSAGE);
                return;
            }

            double[] vector = new double[vectorSize];

            System.out.println(INPUT_VECTOR_PROMPT);

            for (int i = 0; i < vectorSize; i++) {
                vector[i] = scanner.nextDouble();
            }

            try {
                double norm = normP(exponent, vector, vectorSize);
                System.out.printf(OUTPUT_FORMAT, norm);
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static double normP(double exponent, double[] vector, int vectorSize) {
        if (vector == null || vectorSize < MINIMUM_VECTOR_SIZE || vector.length != vectorSize) {
            throw new IllegalArgumentException(INVALID_VECTOR_MESSAGE);
        }

        if (Double.isNaN(exponent)
                || (exponent < MINIMUM_HOLDER_EXPONENT && exponent != CHEBYSHEV_EXPONENT)) {
            throw new IllegalArgumentException(INVALID_EXPONENT_MESSAGE);
        }

        if (exponent == CHEBYSHEV_EXPONENT || Double.isInfinite(exponent)) {
            return calculateChebyshevNorm(vector, vectorSize);
        }

        return calculateHolderNorm(exponent, vector, vectorSize);
    }

    private static double calculateChebyshevNorm(double[] vector, int vectorSize) {
        double maximum = ZERO_VALUE;

        for (int i = 0; i < vectorSize; i++) {
            double absoluteValue = Math.abs(vector[i]);

            if (absoluteValue > maximum) {
                maximum = absoluteValue;
            }
        }

        return maximum;
    }

    private static double calculateHolderNorm(double exponent, double[] vector, int vectorSize) {
        double sum = ZERO_VALUE;

        for (int i = 0; i < vectorSize; i++) {
            sum += Math.pow(Math.abs(vector[i]), exponent);
        }

        return Math.pow(sum, POWER_UNIT / exponent);
    }
}