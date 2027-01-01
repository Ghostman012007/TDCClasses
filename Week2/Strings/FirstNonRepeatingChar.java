package Week2.Strings;

import java.util.Scanner;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        int[] freq = new int[128];
        boolean found = false;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < 128) freq[ch]++;
        }
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < 128 && freq[ch] == 1){
                System.out.println("First non repeating character is: " + ch);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("No non repeating character exists");
        sc.close();
    }
}
