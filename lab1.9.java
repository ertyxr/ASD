import java.util.Scanner;

public class SpiralMatrixFiller {
    private static final String INPUT_SIZE_PROMPT = "Введите размер квадратной матрицы: ";
    private static final String INVALID_SIZE_MESSAGE = "Размер матрицы должен быть натуральным числом.";
    private static final String ELEMENT_SEPARATOR = " ";

    private static final int MATRIX_INDEX_OFFSET = 1;
    private static final int MINIMUM_MATRIX_SIZE = 1;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_SIZE_PROMPT);
            int matrixSize = scanner.nextInt();

            if (matrixSize < MINIMUM_MATRIX_SIZE) {
                System.out.println(INVALID_SIZE_MESSAGE);
                return;
            }

            int[][] matrix = fillSpiral(matrixSize);

            printMatrix(matrix);
        }
    }

    private static int[][] fillSpiral(int matrixSize) {
        int[][] matrix = new int[matrixSize][matrixSize];
        int topBoundary = 0;
        int bottomBoundary = matrixSize - MATRIX_INDEX_OFFSET;
        int leftBoundary = 0;
        int rightBoundary = matrixSize - MATRIX_INDEX_OFFSET;
        int currentNumber = 1;

        while (topBoundary <= bottomBoundary && leftBoundary <= rightBoundary) {
            for (int rowIndex = topBoundary; rowIndex <= bottomBoundary; rowIndex++) {
                matrix[rowIndex][leftBoundary] = currentNumber;
                currentNumber++;
            }
            leftBoundary++;

            for (int columnIndex = leftBoundary; columnIndex <= rightBoundary; columnIndex++) {
                matrix[bottomBoundary][columnIndex] = currentNumber;
                currentNumber++;
            }
            bottomBoundary--;

            if (leftBoundary <= rightBoundary) {
                for (int rowIndex = bottomBoundary; rowIndex >= topBoundary; rowIndex--) {
                    matrix[rowIndex][rightBoundary] = currentNumber;
                    currentNumber++;
                }
                rightBoundary--;
            }

            if (topBoundary <= bottomBoundary) {
                for (int columnIndex = rightBoundary; columnIndex >= leftBoundary; columnIndex--) {
                    matrix[topBoundary][columnIndex] = currentNumber;
                    currentNumber++;
                }
                topBoundary++;
            }
        }

        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value);
                System.out.print(ELEMENT_SEPARATOR);
            }
            System.out.println();
        }
    }
}