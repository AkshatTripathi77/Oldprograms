import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        System.out.println("Sum of three numbers");
        Scanner S = new Scanner(System.in);
        System.out.println("Enter the first number");
        int a = S.nextInt();
        System.out.println("Enter the second number");
        int b = S.nextInt();
        System.out.println("Enter the 3rd number");
        int c = S.nextInt();
        int sum = a+b+c;
        System.out.println(sum);


    }
}
