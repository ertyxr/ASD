public class LinVector<T extends Number> {
    private static final String SIZE_MISMATCH_MESSAGE =
            "Размеры векторов должны совпадать.";
    private static final String INVALID_INDEX_MESSAGE =
            "Индекс компоненты выходит за границы вектора.";
    private static final String NULL_COMPONENTS_MESSAGE =
            "Массив компонент не может быть null.";
    private static final String TO_STRING_PREFIX = "LinVector{";
    private static final String TO_STRING_SUFFIX = "}";
    private static final String TO_STRING_SEPARATOR = ", ";

    private static final String DEMO_FIRST_VECTOR_FORMAT = "Первый вектор: %s%n";
    private static final String DEMO_SECOND_VECTOR_FORMAT = "Второй вектор: %s%n";
    private static final String DEMO_ADD_FORMAT = "Сумма: %s%n";
    private static final String DEMO_SUBTRACT_FORMAT = "Разность: %s%n";
    private static final String DEMO_MULTIPLY_FORMAT = "Умножение на %.1f: %s%n";
    private static final String DEMO_DOT_PRODUCT_FORMAT = "Скалярное произведение: %.2f%n";
    private static final String DEMO_NORM_FORMAT = "Норма первого вектора: %.2f%n";
    private static final String DEMO_ZERO_FORMAT = "Нулевой вектор: %s%n";

    private final T[] components;

    public LinVector(T[] components) {
        if (components == null) {
            throw new IllegalArgumentException(NULL_COMPONENTS_MESSAGE);
        }

        this.components = components.clone();
    }

    public LinVector(LinVector<T> other) {
        this.components = other.components.clone();
    }

    public static <T extends Number> LinVector<T> zero(int size, T zeroValue) {
        @SuppressWarnings("unchecked")
        T[] zeros = (T[]) new Number[size];

        for (int i = 0; i < size; i++) {
            zeros[i] = zeroValue;
        }

        return new LinVector<>(zeros);
    }

    public int size() {
        return components.length;
    }

    public T getComponent(int index) {
        if (index < 0 || index >= components.length) {
            throw new IllegalArgumentException(INVALID_INDEX_MESSAGE);
        }

        return components[index];
    }

    public LinVector<Double> add(LinVector<T> other) {
        checkSizes(other);
        Double[] result = new Double[components.length];

        for (int i = 0; i < components.length; i++) {
            result[i] = components[i].doubleValue() + other.components[i].doubleValue();
        }

        return new LinVector<>(result);
    }

    public LinVector<Double> subtract(LinVector<T> other) {
        checkSizes(other);
        Double[] result = new Double[components.length];

        for (int i = 0; i < components.length; i++) {
            result[i] = components[i].doubleValue() - other.components[i].doubleValue();
        }

        return new LinVector<>(result);
    }

    public LinVector<Double> multiply(double scalar) {
        Double[] result = new Double[components.length];

        for (int i = 0; i < components.length; i++) {
            result[i] = components[i].doubleValue() * scalar;
        }

        return new LinVector<>(result);
    }

    public double dotProduct(LinVector<T> other) {
        checkSizes(other);
        double sum = 0.0;

        for (int i = 0; i < components.length; i++) {
            sum += components[i].doubleValue() * other.components[i].doubleValue();
        }

        return sum;
    }

    public double norm() {
        double sum = 0.0;

        for (T component : components) {
            sum += Math.pow(component.doubleValue(), 2.0);
        }

        return Math.sqrt(sum);
    }

    private void checkSizes(LinVector<T> other) {
        if (components.length != other.components.length) {
            throw new IllegalArgumentException(SIZE_MISMATCH_MESSAGE);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder(TO_STRING_PREFIX);

        for (int i = 0; i < components.length; i++) {
            builder.append(components[i]);

            if (i < components.length - 1) {
                builder.append(TO_STRING_SEPARATOR);
            }
        }

        builder.append(TO_STRING_SUFFIX);

        return builder.toString();
    }

    public static void main(String[] arguments) {
        Double[] firstComponents = {1.0, 2.0, 3.0};
        Double[] secondComponents = {4.0, 5.0, 6.0};
        double scalar = 2.0;
        double zeroValue = 0.0;
        int zeroVectorSize = 3;

        LinVector<Double> firstVector = new LinVector<>(firstComponents);
        LinVector<Double> secondVector = new LinVector<>(secondComponents);

        System.out.printf(DEMO_FIRST_VECTOR_FORMAT, firstVector);
        System.out.printf(DEMO_SECOND_VECTOR_FORMAT, secondVector);

        System.out.printf(DEMO_ADD_FORMAT, firstVector.add(secondVector));
        System.out.printf(DEMO_SUBTRACT_FORMAT, firstVector.subtract(secondVector));
        System.out.printf(DEMO_MULTIPLY_FORMAT, scalar, firstVector.multiply(scalar));
        System.out.printf(DEMO_DOT_PRODUCT_FORMAT, firstVector.dotProduct(secondVector));
        System.out.printf(DEMO_NORM_FORMAT, firstVector.norm());

        LinVector<Double> zeroVector = LinVector.zero(zeroVectorSize, zeroValue);
        System.out.printf(DEMO_ZERO_FORMAT, zeroVector);
    }
}