import java.util.Scanner;

public class MatrixMultiplier {
    private static final String INPUT_ROWS_PROMPT = "Введите количество строк матрицы %s: ";
    private static final String INPUT_COLUMNS_PROMPT = "Введите количество столбцов матрицы %s: ";
    private static final String INPUT_MATRIX_PROMPT = "Введите элементы матрицы %s построчно:";
    private static final String INVALID_DIMENSIONS_MESSAGE =
            "Количество столбцов первой матрицы должно совпадать с количеством строк второй матрицы.";
    private static final String INVALID_SIZE_MESSAGE = "Размеры матриц должны быть натуральными числами.";
    private static final String RESULT_HEADER = "Результат умножения матриц:";
    private static final String ELEMENT_SEPARATOR = " ";

    private static final String FIRST_MATRIX_NAME = "A";
    private static final String SECOND_MATRIX_NAME = "B";
    private static final int MINIMUM_MATRIX_SIZE = 1;

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            int firstRows = readDimension(scanner, INPUT_ROWS_PROMPT, FIRST_MATRIX_NAME);
            int firstColumns = readDimension(scanner, INPUT_COLUMNS_PROMPT, FIRST_MATRIX_NAME);
            int secondRows = readDimension(scanner, INPUT_ROWS_PROMPT, SECOND_MATRIX_NAME);
            int secondColumns = readDimension(scanner, INPUT_COLUMNS_PROMPT, SECOND_MATRIX_NAME);

            if (firstRows < MINIMUM_MATRIX_SIZE || firstColumns < MINIMUM_MATRIX_SIZE
                    || secondRows < MINIMUM_MATRIX_SIZE || secondColumns < MINIMUM_MATRIX_SIZE) {
                System.out.println(INVALID_SIZE_MESSAGE);
                return;
            }

            if (firstColumns != secondRows) {
                System.out.println(INVALID_DIMENSIONS_MESSAGE);
                return;
            }

            int[][] firstMatrix = readMatrix(scanner, firstRows, firstColumns, FIRST_MATRIX_NAME);
            int[][] secondMatrix = readMatrix(scanner, secondRows, secondColumns, SECOND_MATRIX_NAME);

            int[][] resultMatrix = multiplyMatrices(firstMatrix, secondMatrix);

            System.out.println(RESULT_HEADER);
            printMatrix(resultMatrix);
        }
    }

    private static int readDimension(Scanner scanner, String promptFormat, String matrixName) {
        System.out.printf(promptFormat, matrixName);
        return scanner.nextInt();
    }

    private static int[][] readMatrix(Scanner scanner, int rows, int columns, String matrixName) {
        int[][] matrix = new int[rows][columns];

        System.out.println(String.format(INPUT_MATRIX_PROMPT, matrixName));

        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                matrix[rowIndex][columnIndex] = scanner.nextInt();
            }
        }

        return matrix;
    }

    private static int[][] multiplyMatrices(int[][] firstMatrix, int[][] secondMatrix) {
        int firstRows = firstMatrix.length;
        int firstColumns = firstMatrix[0].length;
        int secondColumns = secondMatrix[0].length;

        int[][] resultMatrix = new int[firstRows][secondColumns];

        for (int rowIndex = 0; rowIndex < firstRows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < secondColumns; columnIndex++) {
                int sum = 0;
                for (int innerIndex = 0; innerIndex < firstColumns; innerIndex++) {
                    sum += firstMatrix[rowIndex][innerIndex] * secondMatrix[innerIndex][columnIndex];
                }
                resultMatrix[rowIndex][columnIndex] = sum;
            }
        }

        return resultMatrix;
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