public class TriangleClassifier {
    public static final String INVALID_INPUT = "Invalid Input";
    public static final String NOT_A_TRIANGLE = "Not a Triangle";
    public static final String EQUILATERAL = "Equilateral";
    public static final String ISOSCELES = "Isosceles";
    public static final String SCALENE = "Scalene";


    public static String classifyTriangle(int a, int b, int c) {
        //Kiểm tra biên đầu vào
        if (a < 1 || b < 1 || c < 1 || a > 100 || b > 100 || c > 100) {
            return INVALID_INPUT;
        }

        //Kiểm tra bất đẳng thức tam giác
        if ((a + b <= c) || (a + c <= b) || (b + c <= a)) {
            return NOT_A_TRIANGLE;
        }

        //Kiểm tra các cạnh bằng nhau
        boolean c2 = (a == b);
        boolean c3 = (b == c);
        boolean c4 = (a == c);

        //Rule 2: a=b=c Tam giác đều
        if (c2 && c3) {
            return EQUILATERAL;
        }

        //Rule 3, 4, 5: Tam giác cân
        if (c2 || c3 || c4) {
            return ISOSCELES;
        }

        //Rule 6: Tam giác thường
        return SCALENE;
    }
}
