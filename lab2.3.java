import java.util.Arrays;

public class Vector3D {
    private static final int COMPONENT_COUNT = 3;
    private static final String COMPONENT_INDEX_MESSAGE =
            "Индекс компоненты должен быть от 0 до 2.";
    private static final String TO_STRING_FORMAT = "(%.2f, %.2f, %.2f)";
    private static final double ZERO_LENGTH = 0.0;
    private static final double SQUARE_POWER = 2.0;

    private static final String DEMO_FIRST_FORMAT = "Первый вектор: %s%n";
    private static final String DEMO_SECOND_FORMAT = "Второй вектор: %s%n";
    private static final String DEMO_LENGTH_FORMAT = "Длина первого вектора: %.4f%n";
    private static final String DEMO_ANGLE_FORMAT = "Угол между векторами: %.4f рад%n";
    private static final String DEMO_MULTIPLY_FORMAT = "Первый вектор * 2: %s%n";
    private static final String DEMO_ADD_FORMAT = "Сумма векторов: %s%n";
    private static final String DEMO_SUBTRACT_FORMAT = "Разность векторов: %s%n";
    private static final String DEMO_DOT_PRODUCT_FORMAT = "Скалярное произведение: %.4f%n";
    private static final String DEMO_CROSS_PRODUCT_FORMAT = "Векторное произведение: %s%n";
    private static final String DEMO_EQUALS_FORMAT = "Равенство первому вектору: %b%n";

    private final double[] components;

    public Vector3D(double firstComponent, double secondComponent, double thirdComponent) {
        this.components = new double[] {firstComponent, secondComponent, thirdComponent};
    }

    public double getComponent(int index) {
        if (index < 0 || index >= COMPONENT_COUNT) {
            throw new IllegalArgumentException(COMPONENT_INDEX_MESSAGE);
        }

        return components[index];
    }

    public double length() {
        double sum = 0.0;

        for (double component : components) {
            sum += Math.pow(component, SQUARE_POWER);
        }

        return Math.sqrt(sum);
    }

    public double angle(Vector3D other) {
        double dotProduct = dotProduct(other);
        double lengthProduct = length() * other.length();

        if (lengthProduct == ZERO_LENGTH) {
            throw new ArithmeticException(COMPONENT_INDEX_MESSAGE);
        }

        return Math.acos(dotProduct / lengthProduct);
    }

    public Vector3D multiply(double scalar) {
        return new Vector3D(
                components[0] * scalar,
                components[1] * scalar,
                components[2] * scalar);
    }

    public Vector3D add(Vector3D other) {
        return new Vector3D(
                components[0] + other.components[0],
                components[1] + other.components[1],
                components[2] + other.components[2]);
    }

    public Vector3D subtract(Vector3D other) {
        return new Vector3D(
                components[0] - other.components[0],
                components[1] - other.components[1],
                components[2] - other.components[2]);
    }

    public double dotProduct(Vector3D other) {
        return components[0] * other.components[0]
                + components[1] * other.components[1]
                + components[2] * other.components[2];
    }

    public Vector3D crossProduct(Vector3D other) {
        double firstComponent = components[1] * other.components[2]
                - components[2] * other.components[1];
        double secondComponent = components[2] * other.components[0]
                - components[0] * other.components[2];
        double thirdComponent = components[0] * other.components[1]
                - components[1] * other.components[0];

        return new Vector3D(firstComponent, secondComponent, thirdComponent);
    }

    @Override
    public String toString() {
        return String.format(TO_STRING_FORMAT, components[0], components[1], components[2]);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other instanceof Vector3D == false) {
            return false;
        }

        Vector3D otherVector = (Vector3D) other;

        return Arrays.equals(components, otherVector.components);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(components);
    }

    public static void main(String[] arguments) {
        double scalar = 2.0;

        Vector3D firstVector = new Vector3D(1.0, 2.0, 3.0);
        Vector3D secondVector = new Vector3D(4.0, 5.0, 6.0);
        Vector3D equalToFirst = new Vector3D(1.0, 2.0, 3.0);

        System.out.printf(DEMO_FIRST_FORMAT, firstVector);
        System.out.printf(DEMO_SECOND_FORMAT, secondVector);
        System.out.printf(DEMO_LENGTH_FORMAT, firstVector.length());
        System.out.printf(DEMO_ANGLE_FORMAT, firstVector.angle(secondVector));
        System.out.printf(DEMO_MULTIPLY_FORMAT, firstVector.multiply(scalar));
        System.out.printf(DEMO_ADD_FORMAT, firstVector.add(secondVector));
        System.out.printf(DEMO_SUBTRACT_FORMAT, firstVector.subtract(secondVector));
        System.out.printf(DEMO_DOT_PRODUCT_FORMAT, firstVector.dotProduct(secondVector));
        System.out.printf(DEMO_CROSS_PRODUCT_FORMAT, firstVector.crossProduct(secondVector));
        System.out.printf(DEMO_EQUALS_FORMAT, firstVector.equals(equalToFirst));
    }
}