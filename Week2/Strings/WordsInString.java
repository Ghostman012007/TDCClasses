package Week2.Strings;

import java.util.Scanner;

public class WordsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        boolean inWord = false;
        int words = 0;
        for(int i = 0; i < s.length(); i++){
            if(Character.isWhitespace(s.charAt(i))) inWord = false;
            else if(!inWord){
                words++;
                inWord = true;
            }
        }
        System.out.println("No. of Words: " + (words));
        sc.close();
    }
}
