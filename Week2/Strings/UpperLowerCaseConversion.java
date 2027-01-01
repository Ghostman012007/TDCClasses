package Week2.Strings;

import java.util.Scanner;

public class UpperLowerCaseConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        char[] uppercase = new char[s.length()], lowercase = new char[s.length()];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                lowercase[i] = ch;
                uppercase[i] = (char)(ch - 32);
            }
            else if(ch >= 'A' && ch <= 'Z'){
                lowercase[i] = (char)(ch + 32);
                uppercase[i] = ch;
            }
            else{
                lowercase[i] = ch;
                uppercase[i] = ch;
            }
        }
        System.out.print("Lowercase: ");
        System.out.println(lowercase);
        System.out.print("Uppercase: ");
        System.out.println(uppercase);
        sc.close();
    }
}
