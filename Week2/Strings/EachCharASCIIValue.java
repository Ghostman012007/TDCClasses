package Week2.Strings;

import java.util.Scanner;

public class EachCharASCIIValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        for(int i = 0; i < s.length(); i++){
            System.out.println(s.charAt(i) + " = " + (int)s.charAt(i) + " ");
        }
        System.out.println();
        sc.close();
    }
}
