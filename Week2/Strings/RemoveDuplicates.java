package Week2.Strings;

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        boolean[] seen = new boolean[128];
        StringBuilder sb = new StringBuilder(s.length());
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < 128 && !seen[ch]){
                seen[ch] = true;
                sb.append(ch);
            }
        }
        System.out.println("After Removal: " + sb);
        sc.close();
    }
}
