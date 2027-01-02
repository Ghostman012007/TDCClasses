package Week2.Arrays;

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        boolean isPalindrome = true;
        int i = 0, j = n - 1;
        while(i < j){
            if(arr[i] != arr[j]){
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }
        if(isPalindrome) System.out.println("The given array is a Palindrome.");
        else System.out.println("Not Palindrome");
        sc.close();
    }
}
