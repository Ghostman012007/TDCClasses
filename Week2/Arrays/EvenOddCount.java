package Week2.Arrays;

import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt(), even = 0;
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            if(x % 2 == 0) even++;
        }
        System.out.println("Evens = " + even + ", Odd = " + (n - even));
        sc.close();
    }
}
