import java.util.Scanner;

public class Task3 {
    private static final String INPUT_SEGMENTS = "Введите четыре числа a, b, c, d: ";
    private static final String FIRST_SEGMENT_MESSAGE =
            "Ошибка: для первого отрезка начало должно быть не больше конца.";
    private static final String SECOND_SEGMENT_MESSAGE =
            "Ошибка: для второго отрезка начало должно быть не больше конца.";
    private static final String EMPTY_MESSAGE = "Пересечение пусто.";
    private static final String INTERSECTION = "Пересечение: [%.2f, %.2f]";

    public static void main(String[] arguments) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(INPUT_SEGMENTS);
            double firstStart = scanner.nextDouble();
            double firstEnd = scanner.nextDouble();
            double secondStart = scanner.nextDouble();
            double secondEnd = scanner.nextDouble();

            Segment firstSegment = new Segment(firstStart, firstEnd);
            Segment secondSegment = new Segment(secondStart, secondEnd);

            boolean firstValid = firstSegment.isValid();
            boolean secondValid = secondSegment.isValid();

            if (!firstValid) {
                System.out.println(FIRST_SEGMENT_MESSAGE);
            }

            if (!secondValid) {
                System.out.println(SECOND_SEGMENT_MESSAGE);
            }

            if (!firstValid || !secondValid) {
                return;
            }

            Segment intersection = firstSegment.intersect(secondSegment);

            if (intersection == null) {
                System.out.println(EMPTY_MESSAGE);
            } else {
                System.out.println(String.format(INTERSECTION,
                        intersection.getStart(), intersection.getEnd()));
            }
        }
    }

    private static class Segment {
        private final double start;
        private final double end;

        public Segment(double start, double end) {
            this.start = start;
            this.end = end;
        }

        public double getStart() {
            return start;
        }

        public double getEnd() {
            return end;
        }

        public boolean isValid() {
            return start <= end;
        }

        public Segment intersect(Segment other) {
            double left = Math.max(start, other.start);
            double right = Math.min(end, other.end);

            if (left > right) {
                return null;
            }

            return new Segment(left, right);
        }
    }
}