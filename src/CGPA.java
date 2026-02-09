import java.util.Scanner;

public class CGPA {
    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        System.out.println("The CGPA of the student is:-");
        System.out.println("The marks in hindi is");
        Float a = S.nextFloat();
        System.out.println("THE marks in maths is");
        Float b = S.nextFloat();
        System.out.println("The marks in Science is");
        Float c = S.nextFloat();
        Float CGPA = (a+b+c)/30;

        System.out.println(CGPA);

    }
}
