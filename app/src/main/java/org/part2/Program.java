package org.part2;

import java.math.BigDecimal;
import java.util.InputMismatchException;

public class Program {

        public static void main(String[] args) {
                try {
                        System.out.println(args[0] + " " + args[2] + " " + args[1] + " = " + calculate(args));
                } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Not enough args");
                        return;
                } catch (NumberFormatException e) {
                        System.out.println("Wrong number formatting");
                        return;
                } catch (InputMismatchException e) {
                        if (e.getMessage().equals("oper")) {
                                System.out.println("Wrong operation");
                        } else if (e.getMessage().equals("args")) {
                                System.out.println("Too many args");
                        }
                        return;
                } catch (ArithmeticException e) {
                        System.out.println("Devision by zero");
                        return;
                }
        }

        public static BigDecimal calculate(String[] args) throws NumberFormatException, ArithmeticException, ArrayIndexOutOfBoundsException {
                BigDecimal bigDecimal1 = new BigDecimal(args[0]);
                BigDecimal bigDecimal2 = new BigDecimal(args[1]);

                if (args.length > 3) {
                        throw new InputMismatchException("args");
                }
                
                if (args[2].length() != 1){
                        throw new InputMismatchException("oper");
                }

                char op = args[2].charAt(0);

                BigDecimal result = new BigDecimal(0);

                switch (op) {
                        case '+':
                                result = Calculator.add(bigDecimal1, bigDecimal2);
                                break;

                        case '-':
                                result = Calculator.sub(bigDecimal1, bigDecimal2);
                                break;

                        case '*':
                                result = Calculator.mult(bigDecimal1, bigDecimal2);
                                break;

                        case '/':
                                result = Calculator.dev(bigDecimal1, bigDecimal2);
                                break;

                        default:
                                throw new InputMismatchException();
                }

                return result;
        }
}
