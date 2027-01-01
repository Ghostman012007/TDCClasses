package Week2.Strings;

import java.util.Scanner;

public class ConsonantVowelCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        int vowels = 0, consonants = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = Character.toLowerCase(s.charAt(i));
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou".indexOf(ch) != -1) vowels++;
                else consonants++;
            }
        }
        System.out.println("No. of Vowels: " + vowels + "\nNo. of Consonants: " + consonants);
        sc.close();
    }
}