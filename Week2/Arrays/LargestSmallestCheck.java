package Week2.Arrays;

import java.util.Scanner;

public class LargestSmallestCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt(), max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            if(x > max) max = x;
            if(x < min) min = x;
        }
        System.out.println("Largest = " + max + ", Smallest = " + min);
        sc.close();
    }
}
