import java.util.Scanner;

public class Task2 {
    private static final String INPUT_NUMBERS = "Введите два целых числа: ";
    private static final String EQUAL = "Числа равны: %d = %d";
    private static final String MAX = "max(%d, %d) = %d";

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_NUMBERS);
            int firstNumber = scanner.nextInt();
            int secondNumber = scanner.nextInt();

            NumberPair pair = new NumberPair(firstNumber, secondNumber);

            if (pair.areEqual()) {
                System.out.println(String.format(EQUAL, firstNumber, secondNumber));
            } else {
                int maximum = pair.findMaximum();
                System.out.println(String.format(MAX, firstNumber, secondNumber, maximum));
            }
        }
    }

    private static class NumberPair {
        private final int firstNumber;
        private final int secondNumber;

        public NumberPair(int firstNumber, int secondNumber) {
            this.firstNumber = firstNumber;
            this.secondNumber = secondNumber;
        }

        public boolean areEqual() {
            return firstNumber == secondNumber;
        }

        public int findMaximum() {
            if (firstNumber > secondNumber) {
                return firstNumber;
            } else {
                return secondNumber;
            }
        }
    }
}