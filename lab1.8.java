import java.util.Scanner;

public class DiagonalSnakeMatrix {
    private static final String INPUT_SIZE_PROMPT = "Введите размер квадратной матрицы: ";
    private static final String INVALID_SIZE_MESSAGE = "Размер матрицы должен быть натуральным числом.";
    private static final String ELEMENT_SEPARATOR = " ";

    private static final int MATRIX_INDEX_OFFSET = 1;
    private static final int DIAGONAL_COUNT_MULTIPLIER = 2;
    private static final int EVEN_DIVISOR = 2;
    private static final int ROW_STEP_UP = -1;
    private static final int ROW_STEP_DOWN = 1;
    private static final int MINIMUM_MATRIX_SIZE = 1;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_SIZE_PROMPT);
            int matrixSize = scanner.nextInt();

            if (matrixSize < MINIMUM_MATRIX_SIZE) {
                System.out.println(INVALID_SIZE_MESSAGE);
                return;
            }

            int[][] matrix = fillDiagonalSnake(matrixSize);

            printMatrix(matrix);
        }
    }

    private static int[][] fillDiagonalSnake(int matrixSize) {
        int[][] matrix = new int[matrixSize][matrixSize];
        int number = 1;
        int lastDiagonalSum = DIAGONAL_COUNT_MULTIPLIER * (matrixSize - MATRIX_INDEX_OFFSET);

        for (int diagonalSum = 0; diagonalSum <= lastDiagonalSum; diagonalSum++) {
            boolean evenDiagonal = diagonalSum % EVEN_DIVISOR == 0;

            int startRow;
            int endRow;
            int rowStep;

            if (evenDiagonal) {
                startRow = Math.min(diagonalSum, matrixSize - MATRIX_INDEX_OFFSET);
                endRow = Math.max(0, diagonalSum - (matrixSize - MATRIX_INDEX_OFFSET));
                rowStep = ROW_STEP_UP;
            } else {
                startRow = Math.max(0, diagonalSum - (matrixSize - MATRIX_INDEX_OFFSET));
                endRow = Math.min(diagonalSum, matrixSize - MATRIX_INDEX_OFFSET);
                rowStep = ROW_STEP_DOWN;
            }

            for (int rowIndex = startRow; rowIndex != endRow + rowStep; rowIndex += rowStep) {
                int columnIndex = diagonalSum - rowIndex;
                matrix[rowIndex][columnIndex] = number;
                number++;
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