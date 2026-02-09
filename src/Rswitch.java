
import java.util.Scanner;

public class Rswitch {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter the age");
        Scanner s = new Scanner(System.in);
        age = s.nextInt();
        switch (age){
            case 18:
                System.out.println("You are a starter");
                break;
                case 24:
                    System.out.println(" you are Rookie");
                    break;
            case 30:
                System.out.println("you are good");
                break;
            default:
                System.out.println("Keep growing");


    }
}}
