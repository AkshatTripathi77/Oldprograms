import java.util.Scanner;
public class Cal_percentage {
    public static void main(String[] args) {
        System.out.println("The percentage of the student is:-");
        Scanner Sc = new Scanner(System.in);
        System.out.println("Hindi:");
        Float a = Sc.nextFloat();
        System.out.println("Maths");
        Float b = Sc.nextFloat();
        System.out.println("Science");
        Float c = Sc.nextFloat();
        System.out.println("English");
        Float d = Sc.nextFloat();
        System.out.println("SST");
        Float e = Sc.nextFloat();
        Float percentage = (a+b+c+d+e)/5;
                System.out.println(percentage);
    }
}
