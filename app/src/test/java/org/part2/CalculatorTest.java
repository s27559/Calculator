package org.part2;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.MathContext;

import org.junit.jupiter.api.Test;

public class CalculatorTest {
        private String big = "0000000000000000000000000";

        @Test
        void testAdd(){
                BigDecimal test = new BigDecimal("5");
                assertTrue(test.equals(Calculator.add(new BigDecimal("2"), new BigDecimal("3"))));
        }

        @Test
        void testAddBig(){
                BigDecimal test = new BigDecimal("5" + big);
                assertTrue(test.equals(Calculator.add(new BigDecimal("2" + big), new BigDecimal("3" + big))));
        }

        @Test
        void testSub(){
                BigDecimal test = new BigDecimal("-1");
                assertTrue(test.equals(Calculator.sub(new BigDecimal("2"), new BigDecimal("3"))));
        }

        @Test
        void testSubBig(){
                BigDecimal test = new BigDecimal("-1" + big);
                assertTrue(test.equals(Calculator.sub(new BigDecimal("2" + big), new BigDecimal("3" + big))));
        }

        @Test
        void testMult(){
                BigDecimal test = new BigDecimal("6");
                assertTrue(test.equals(Calculator.mult(new BigDecimal("2"), new BigDecimal("3"))));
        }

        @Test
        void testMultBig(){
                BigDecimal test = new BigDecimal("6" + big + big);
                assertTrue(test.equals(Calculator.mult(new BigDecimal("2" + big), new BigDecimal("3" + big))));
        }

        @Test
        void testDev(){
                BigDecimal test = new BigDecimal("0.5");
                assertTrue(test.equals(Calculator.dev(new BigDecimal("2"), new BigDecimal("4"))));
        }

        @Test
        void testDevBig(){
                BigDecimal test = new BigDecimal("0.5");
                assertTrue(test.equals(Calculator.dev(new BigDecimal("2" + big), new BigDecimal("4" + big))));
        }
        
        @Test
        void testDevInfExpansion(){
                BigDecimal test = new BigDecimal("0.667");
                assertTrue(test.equals(Calculator.dev(new BigDecimal("2"), new BigDecimal("3")).round(new MathContext(3))));
        }

        @Test
        void testDevByZero(){
                assertThrows(ArithmeticException.class, () -> Calculator.dev(new BigDecimal(1), new BigDecimal(0)));
        }
}
