import java.util.Scanner;

public class Task4 {
    private static final String INPUT = "Введите выражение (число оператор число): ";
    private static final String OPERATOR_MESSAGE = "Ошибка: неверный оператор.";
    private static final String DIVISION_ZERO_MESSAGE = "Ошибка: деление на ноль.";
    private static final String BASE_MESSAGE =
            "Ошибка: для возведения в степень основание должно быть положительным.";
    private static final String RESULT = "Результат: %.4f";

    private static final double ZERO_VALUE = 0.0;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT);
            double leftOperand = scanner.nextDouble();
            String operatorToken = scanner.next();
            double rightOperand = scanner.nextDouble();

            char operator = operatorToken.charAt(0);
            Calculator calculator = new Calculator();

            try {
                double result = calculator.calculate(leftOperand, rightOperand, operator);
                System.out.println(String.format(RESULT, result));
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private static class Calculator {
        public double calculate(double leftOperand, double rightOperand, char operator) {
            switch (operator) {
                case '+':
                    return leftOperand + rightOperand;
                case '-':
                    return leftOperand - rightOperand;
                case '*':
                    return leftOperand * rightOperand;
                case '/':
                    if (rightOperand == ZERO_VALUE) {
                        throw new IllegalArgumentException(DIVISION_ZERO_MESSAGE);
                    }
                    return leftOperand / rightOperand;
                case '^':
                    if (leftOperand <= ZERO_VALUE) {
                        throw new IllegalArgumentException(BASE_MESSAGE);
                    }
                    return Math.exp(rightOperand * Math.log(leftOperand));
                default:
                    throw new IllegalArgumentException(OPERATOR_MESSAGE);
            }
        }
    }
}