public class TriangleClassifier {
    public static String Triangle(int a, int b, int c) {
        // Điều kiện không phải tam giác
        if (a <= 0 || b <= 0 || c <= 0) {
            return "Không phải là tam giác";
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "Không phải là tam giác";
        }

        // Tam giác đều
        if (a == b && b == c) {
            return "Tam giác đều";
        }

        // Tam giác cân
        if (a == b || a == c || b == c) {
            return "Tam giác cân";
        }

        // Tam giác thường
        return "Tam giác thường";
    }
}
