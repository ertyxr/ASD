import java.util.Scanner;

public class SecondaryDiagonalMirror {
    private static final String INPUT_SIZE_PROMPT = "Введите размер квадратной матрицы: ";
    private static final String INPUT_MATRIX_PROMPT = "Введите элементы матрицы построчно:";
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

            int[][] matrix = readMatrix(scanner, matrixSize);
            int[][] mirroredMatrix = mirrorRelativeToSecondaryDiagonal(matrix);

            printMatrix(mirroredMatrix);
        }
    }

    private static int[][] readMatrix(Scanner scanner, int matrixSize) {
        int[][] matrix = new int[matrixSize][matrixSize];

        System.out.println(INPUT_MATRIX_PROMPT);

        for (int rowIndex = 0; rowIndex < matrixSize; rowIndex++) {
            for (int columnIndex = 0; columnIndex < matrixSize; columnIndex++) {
                matrix[rowIndex][columnIndex] = scanner.nextInt();
            }
        }

        return matrix;
    }

    private static int[][] mirrorRelativeToSecondaryDiagonal(int[][] matrix) {
        int matrixSize = matrix.length;
        int[][] mirroredMatrix = new int[matrixSize][matrixSize];

        for (int rowIndex = 0; rowIndex < matrixSize; rowIndex++) {
            for (int columnIndex = 0; columnIndex < matrixSize; columnIndex++) {
                mirroredMatrix[rowIndex][columnIndex] =
                        matrix[matrixSize - MATRIX_INDEX_OFFSET - columnIndex]
                                [matrixSize - MATRIX_INDEX_OFFSET - rowIndex];
            }
        }

        return mirroredMatrix;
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