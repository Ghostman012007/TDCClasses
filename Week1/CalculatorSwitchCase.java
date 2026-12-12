package TDCClasses.Week1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorSwitchCase {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter the Equation: ");
            int a = sc.nextInt(), b;
            char op = sc.next().charAt(0); // takes a single character input
            b = sc.nextInt();

            switch(op){
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                if(b == 0){
                    throw new ArithmeticException("Cannot divide by zero");
                }
                System.out.println((double) a / b);
                break;
            default:
                throw new IllegalArgumentException("Invalid Operator '" + op + "'. Use only +, -, *, /.");
            }
        } catch (InputMismatchException e){
            System.out.println("Enter valid integer with spaces");
        } catch (ArithmeticException e){
            System.out.println("Math error: " + e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println("Operator error: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
