package Week2.Arrays;

import java.util.Scanner;
// Counts Frequency when elements between 0 t0 9
public class FrequencyOfEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] freq = new int[10];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            freq[x]++;
        }
        for(int i = 0; i < 10; i++){
            if(freq[i] != 0) System.out.println(i + " = " + freq[i]);
        }
        sc.close();
    }
}
