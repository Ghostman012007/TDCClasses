package Week2.Strings;

import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the two Strings: ");
        String s1 = sc.nextLine(), s2 = sc.nextLine();
        boolean isanagram = true;
        if(s1.length() != s2.length()) isanagram = false;
        else{
            int[] freq = new int[128];
            for(int i = 0; i < s1.length(); i++){
                freq[s1.charAt(i)]++;
                freq[s2.charAt(i)]--;
            }
            for(int i = 0; i < 128; i++){
                if(freq[i] != 0){
                    isanagram = false;
                    break;
                }
            }
        }
        if(isanagram) System.out.println("The two strings are anagrams");
        else System.out.println("Not anagrams");
        sc.close();
    }
}
