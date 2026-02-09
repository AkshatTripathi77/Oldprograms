import com.sun.source.doctree.SummaryTree;

import java.net.SocketOption;
import java.sql.SQLOutput;
import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        System.out.println("Sum of the number is");
       Scanner S = new Scanner(System.in);
        System.out.println(" enter the first number ");
        Float a = S.nextFloat();
        System.out.println("Enter the second number");
        Float b = S.nextFloat();
       Float sum = a + b ;
        System.out.println(sum);

    }
}
