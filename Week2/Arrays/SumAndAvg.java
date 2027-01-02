package Week2.Arrays;

import java.util.Scanner;

public class SumAndAvg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        long sum = 0;
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            sum += x;
        }
        System.out.println("Sum of elements = " + sum);
        System.out.println("Average of elements = " + (double)sum / n);
        sc.close();
    }
}
