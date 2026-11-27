import java.util.Scanner;

public class Task1 {
    private static final String INPUT_X = "Введите x: ";
    private static final String RESULT_FX = "f(x) = %.2f";
    private static final double ZERO_VALUE = 0.0;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_X);
            double value = scanner.nextDouble();

            Function function = new Function(value);
            double result = function.calculate();

            System.out.println(String.format(RESULT_FX, result));
        }
    }

    private static class Function {
        private final double value;

        public Function(double value) {
            this.value = value;
        }

        public double calculate() {
            return (value < ZERO_VALUE) ? (-value * value + 1) : (value + 1);
        }
    }
}