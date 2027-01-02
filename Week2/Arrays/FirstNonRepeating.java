package Week2.Arrays;

import java.util.Scanner;
// Input between 0 to 9
public class FirstNonRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] freq = new int[10], arr = new int[n];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            freq[arr[i]]++;
        }
        int ans = -1;
        for(int i = 0; i < n; i++){
            if(freq[arr[i]] == 1){
                ans = arr[i];
                break;
            }
        }
        if(ans == -1) System.out.println("No non repeating element found");
        else System.out.println("First non repeating element is: " + ans);
        sc.close();
    }
}
