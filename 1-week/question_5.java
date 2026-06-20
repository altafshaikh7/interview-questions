import java.util.*;

public class question_5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the First Number : ");
        int x = sc.nextInt();

        System.out.print("Enter the Second Number : ");
        int y = sc.nextInt();

        System.out.print("Enter the Third Number : ");
        int z = sc.nextInt();

        if (x >= y && x >= z)
            System.out.println("Largest Number is : " + x);
        else if (y >= x && y >= z)
            System.out.println("Largest Number is : " + y);
        else
            System.out.println("Largest Number is : " + z);

        sc.close();
    }
}