import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangleClassifierTest {

    //Nhóm 1
    @Test
    void testTC_01_EdgeA_BelowRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(0, 50, 50));
    }

    @Test
    void testTC_02_EdgeA_AboveRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(101, 50, 50));
    }

    @Test
    void testTC_03_EdgeB_BelowRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 0, 50));
    }

    @Test
    void testTC_04_EdgeB_AboveRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 101, 50));
    }

    @Test
    void testTC_05_EdgeC_BelowRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 50, 0));
    }

    @Test
    void testTC_06_EdgeC_AboveRange() {
        assertEquals("Invalid Input", TriangleClassifier.classifyTriangle(50, 50, 101));
    }

    //Nhóm 2
    @Test
    void testTC_07_NotATriangle_Sum() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(10, 20, 50));
    }

    @Test
    void testTC_08_NotATriangle_Edge() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(1, 2, 3));
    }

    @Test
    void testTC_09_Equilateral_Mid() {
        assertEquals("Equilateral", TriangleClassifier.classifyTriangle(50, 50, 50));
    }

    @Test
    void testTC_10_Equilateral_Max() {
        assertEquals("Equilateral", TriangleClassifier.classifyTriangle(100, 100, 100));
    }

    @Test
    void testTC_11_Isosceles_SideC() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(50, 50, 40));
    }

    @Test
    void testTC_12_Isosceles_SideA() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(40, 50, 50));
    }

    @Test
    void testTC_13_Isosceles_SideB() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(50, 40, 50));
    }

    @Test
    void testTC_14_Scalene_Normal() {
        assertEquals("Scalene", TriangleClassifier.classifyTriangle(3, 4, 5));
    }

    @Test
    void testTC_15_Scalene_Max() {
        assertEquals("Scalene", TriangleClassifier.classifyTriangle(98, 99, 100));
    }
}