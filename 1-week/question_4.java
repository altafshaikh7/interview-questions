
import java.util.*;

public class question_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number : ");
        int x = sc.nextInt();

        System.out.println("Enter the Second Number : ");
        int y = sc.nextInt();

        if (x > y) {
            System.out.println("Largest Number is : " + x);
        } else if (x < y) {
            System.out.println("Largest Number is : " + y);
        } else if (x == y) {
            System.out.println("Both Are Same");
        } else
            System.out.println("Invalid Number");

    }
}
