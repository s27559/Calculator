package org.part2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

public class ProgramTest {

        @Test
        void testTooManyArgs(){
                String[] args = {"1", "2", "+", "32"};
                Throwable e = assertThrows(InputMismatchException.class, () -> Program.calculate(args));
                assertTrue(e.getMessage().equals("args"));
                assertDoesNotThrow(() -> Program.main(args));
        }

        @Test
        void testFewArgs(){
                String[] args = {"1", "2"};
                assertThrows(ArrayIndexOutOfBoundsException.class, () -> Program.calculate(args));
                assertDoesNotThrow(() -> Program.main(args));
        }

        @Test
        void testWrongNumerInput(){
                String[] args = {"1", "asd", "+"};
                assertThrows(NumberFormatException.class, () -> Program.calculate(args));
                assertDoesNotThrow(() -> Program.main(args));
        }

        @Test
        void testDevByZero(){
                String[] args = {"1", "0", "/"};
                assertThrows(ArithmeticException.class, () -> Program.calculate(args));
                assertDoesNotThrow(() -> Program.main(args));
        }

        @Test
        void testWrongOperation(){
                String[] args = {"1", "2", "324",};
                Throwable e = assertThrows(InputMismatchException.class, () -> Program.calculate(args));
                assertTrue(e.getMessage().equals("oper"));
                assertDoesNotThrow(() -> Program.main(args));
        }
}
