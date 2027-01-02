package Week2.Arrays;

import java.util.Scanner;

public class SecondMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        long max = Long.MIN_VALUE, smax = Long.MIN_VALUE;
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            if(max < x){
                smax = max;
                max = x;
            }
            else if(x > smax && x != max) smax = x;
        }
        if(smax == Integer.MIN_VALUE) System.out.println("Doesn't exist");
        else System.out.println("Second Largest = " + smax);
        sc.close();
    }
}
