package Week2.Strings;

import java.util.Scanner;

public class CheckDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        boolean onlyDigits = !s.isEmpty();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < '0' || ch > '9'){
                onlyDigits = false;
                break;
            }
        }
        if(onlyDigits) System.out.println("Yes");
        else System.out.println("No");
        sc.close();
    }
}
