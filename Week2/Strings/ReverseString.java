package Week2.Strings;
import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        while(i < j){
            char temp = arr[i];
            arr[i++] = arr[j];
            arr[j--] = temp;
        }
        System.out.print("Reversed String is: ");
        System.out.println(arr);
        sc.close();
    }
}
