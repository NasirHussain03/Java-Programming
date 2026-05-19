package BasicsOfJava;
import java.util.Scanner;

public class sum_of_2Num_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x: ");
        int x = sc.nextInt();
        System.out.println("Enter the value of y: ");
        int y = sc.nextInt();
        int sum = x + y;
        System.out.println("Sum of x and y is: "+sum);
    }
}
