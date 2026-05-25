import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangleClassifierTest {

    //Nhóm 1
    @Test
    void testTC_01() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(0, 50, 50));
    }

    @Test
    void testTC_02() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(101, 50, 50));
    }

    @Test
    void testTC_03() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 0, 50));
    }

    @Test
    void testTC_04() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 101, 50));
    }

    @Test
    void testTC_05() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 50, 0));
    }

    @Test
    void testTC_06() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 50, 101));
    }

    //Nhóm 2
    @Test
    void testTC_07() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(10, 20, 50));
    }

    @Test
    void testTC_08() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(1, 2, 3));
    }

    @Test
    void testTC_09() {
        assertEquals("Equilateral", TriangleClassifier.classifyTriangle(50, 50, 50));
    }

    @Test
    void testTC_10() {
        assertEquals("Equilateral", TriangleClassifier.classifyTriangle(100, 100, 100));
    }

    @Test
    void testTC_11() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(50, 50, 40));
    }

    @Test
    void testTC_12() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(40, 50, 50));
    }

    @Test
    void testTC_13() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(50, 40, 50));
    }

    @Test
    void testTC_14() {
        assertEquals("Scalene", TriangleClassifier.classifyTriangle(3, 4, 5));
    }

    @Test
    void testTC_15() {
        assertEquals("Scalene", TriangleClassifier.classifyTriangle(98, 99, 100));
    }
}