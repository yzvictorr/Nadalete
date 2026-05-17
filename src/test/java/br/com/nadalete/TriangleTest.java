package br.com.nadalete;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TriangleTest {

    @Test
    void shouldReturnScaleneTriangle() {
        assertEquals("SCALENE", Triangle.classify(4, 5, 6));
    }

    @Test
    void shouldReturnIsoscelesTriangle() {
        assertEquals("ISOSCELES", Triangle.classify(5, 5, 3));
    }

    @Test
    void shouldReturnEquilateralTriangle() {
        assertEquals("EQUILATERAL", Triangle.classify(5, 5, 5));
    }

    @Test
    void shouldReturnIsoscelesPermutation1() {
        assertEquals("ISOSCELES", Triangle.classify(5, 5, 3));
    }

    @Test
    void shouldReturnIsoscelesPermutation2() {
        assertEquals("ISOSCELES", Triangle.classify(5, 3, 5));
    }

    @Test
    void shouldReturnIsoscelesPermutation3() {
        assertEquals("ISOSCELES", Triangle.classify(3, 5, 5));
    }

    @Test
    void shouldReturnInvalidWhenHasZero() {
        assertEquals("INVALID", Triangle.classify(0, 4, 5));
    }

    @Test
    void shouldReturnInvalidWhenHasNegativeValue() {
        assertEquals("INVALID", Triangle.classify(-1, 4, 5));
    }

    @Test
    void shouldReturnInvalidEqualCase1() {
        assertEquals("INVALID", Triangle.classify(1, 2, 3));
    }

    @Test
    void shouldReturnInvalidEqualCase2() {
        assertEquals("INVALID", Triangle.classify(2, 3, 1));
    }

    @Test
    void shouldReturnInvalidEqualCase3() {
        assertEquals("INVALID", Triangle.classify(3, 1, 2));
    }

    @Test
    void shouldReturnInvalidLessCase1() {
        assertEquals("INVALID", Triangle.classify(1, 2, 5));
    }

    @Test
    void shouldReturnInvalidLessCase2() {
        assertEquals("INVALID", Triangle.classify(2, 5, 1));
    }

    @Test
    void shouldReturnInvalidLessCase3() {
        assertEquals("INVALID", Triangle.classify(5, 1, 2));
    }

    @Test
    void shouldReturnInvalidAllZeros() {
        assertEquals("INVALID", Triangle.classify(0, 0, 0));
    }
}