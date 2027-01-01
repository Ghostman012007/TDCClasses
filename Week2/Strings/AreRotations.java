package Week2.Strings;

import java.util.Scanner;

public class AreRotations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the two Strings: ");
        String s1 = sc.nextLine(), s2 = sc.nextLine();
        boolean isrotation = s1.length() == s2.length() && s1.concat(s1).contains(s2); 
        if(isrotation) System.out.println("The strings are rotation of each other");
        else System.out.println("Not Rotations");
        sc.close();
    }
}
