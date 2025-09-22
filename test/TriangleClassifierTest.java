import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TriangleClassifierTest {

    @Test
    void testEquilateralTriangle() {
        String result = TriangleClassifier.Triangle(2,2,2);
        assertEquals("Tam giác đều", result);
    }
    @Test
    void testIsoscelesTriangle() {
        String result = TriangleClassifier.Triangle(2,2,3);
        assertEquals("Tam giác cân",  result);
    }
    @Test
    void testNormalTriangle() {
        String result = TriangleClassifier.Triangle(3,4,5);
        assertEquals("Tam giác thường",  result);
    }
    @Test
    void testNotATriangle1() {
        String result = TriangleClassifier.Triangle(8,2,3);
        assertEquals("Không phải là tam giác",  result);
    }
    @Test
    void testNotATriangle2() {
        String result = TriangleClassifier.Triangle(-1,2,1);
        assertEquals("Không phải là tam giác",  result);
    }
    @Test
    void testNotATriangle3() {
        String result = TriangleClassifier.Triangle(0,1,1);
        assertEquals("Không phải là tam giác", result);
    }
}