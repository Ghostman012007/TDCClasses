package Week2.Arrays;

import java.util.Scanner;

public class PositiveNegativeZeroCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt(), positive = 0, zero = 0;
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            if(x > 0) positive++;
            else if(x == 0) zero++;
        }
        System.out.println("Positives = " + positive + ", Negatives = " + (n - (positive + zero)) + ", Zeros = " + zero);
        sc.close();
    }
}
