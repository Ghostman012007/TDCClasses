package Week2.Arrays;

import java.util.Scanner;

public class RemoveZeroes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int k = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] != 0) arr[k++] = arr[i];
        }
        System.out.print("Array after removing zeroes: ");
        for(int i = 0; i < k; i++){
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
