package char_dataset;
import java.util.Scanner;

public class find_the_ASCII_values {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any character: ");
        char ch = sc.next().charAt(0);
        int ASCII = ch;
        System.out.println("ASCII value of "+ch+" is " +ASCII);
    }
}
