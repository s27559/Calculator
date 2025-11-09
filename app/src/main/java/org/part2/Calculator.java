package org.part2;

import java.math.BigDecimal;
import java.math.MathContext;

public class Calculator {

        public static BigDecimal add(BigDecimal val1, BigDecimal val2){
                return val1.add(val2);
        }

        public static BigDecimal sub(BigDecimal val1, BigDecimal val2){
                return val1.subtract(val2);
        }

        public static BigDecimal mult(BigDecimal val1, BigDecimal val2){
                return val1.multiply(val2);
        }

        public static BigDecimal dev(BigDecimal val1, BigDecimal val2) throws ArithmeticException{
                return val1.divide(val2, new MathContext(6));
        }
}
