import java.util.Scanner;

public class greet {
    public static void main(String[] args) {
        System.out.println("What is your name:-");
        Scanner S = new Scanner(System.in);
        String name = S.next();
        System.out.println("Hello " + name +  " Have A Good day");
    }
}
