package Week2.Strings;

import java.util.Scanner;

public class RemoveWhitespace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s.length());
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(!Character.isWhitespace(ch)) sb.append(ch);
        }
        System.out.println(sb);
        sc.close();
    }
}
