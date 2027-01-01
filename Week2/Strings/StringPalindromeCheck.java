package Week2.Strings;

import java.util.Scanner;

public class StringPalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        int i = 0, j = s.length() - 1;
        boolean isPalindrome = true;
        while(i < j){
            if(Character.toLowerCase(s.charAt(i++)) != Character.toLowerCase(s.charAt(j--))){
                isPalindrome = false;
                break;
            } 
        }
        if(isPalindrome) System.out.print(s + " is a Palindrome");
        else System.out.println(s + " is not a Palindrome");
        sc.close();
    }
}
