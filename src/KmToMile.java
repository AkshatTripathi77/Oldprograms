import java.util.Scanner;

public class KmToMile {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        System.out.println("Enter the Distance in kilometer");
        float km = S.nextFloat();
        float miles = (float) (km * 0.6213);
        System.out.println(miles);

    }
}
