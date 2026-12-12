package TDCClasses.Week1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorIfElse {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter the Equation: ");
            int a = sc.nextInt(), b;
            char op = sc.next().charAt(0); // takes a single character input
            b = sc.nextInt();

            if(op == '+') System.out.println(a + b);
            else if(op == '-') System.out.println(a - b);
            else if(op == '*') System.out.println(a * b);
            else if(op == '/'){
                if(b == 0){ // exceptional case 
                    throw new ArithmeticException("Cannot divide by zero.");
                }
                System.out.println((double) a / b); // type casted for accuracy
            } else { // if op != {+, -, *, /} 
                throw new IllegalArgumentException("Invalid Operator '" + op + "'. Use only +, -, *, or /.");
            }
        } catch (InputMismatchException e){ // if the desired input not received
            System.out.println("Enter valid integer with spaces.");
        } catch (ArithmeticException e) {
            System.out.println("Math error: " + e.getMessage());
        } catch (IllegalArgumentException e){
            System.out.println("Operator error: " + e.getMessage());
        } catch (Exception e){ // any other exceptional condtion than the ones stated
            System.out.println("Unexpexted error: " + e.getMessage());
        }
    }
}
