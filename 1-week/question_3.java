
import java.util.*;;

public class question_3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int x = sc.nextInt();

        if (x > 0)
            System.out.println("Positive Number");

        else if (x < 0) {
            System.out.println("Negative Number");
        } else
            System.out.println("Zero");

    }
}
