package Week2.Strings;

import java.util.Scanner;

public class FrequencyOfChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        int[] freq = new int[128];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < 128) freq[ch]++;
        }
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch < 128 && freq[ch] > 0){
                System.out.println(ch + " = " + freq[ch]);
                freq[ch] = 0;
            }
        }
        sc.close();
    }
}
