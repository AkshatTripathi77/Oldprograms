
import java.util.Scanner;
public class elseif {
    public static void main(String[] args) {
        int level;
        System.out.println("Enter the level");
        Scanner s = new Scanner(System.in);
        level = s.nextInt();
        if (level > 80) {
            System.out.println("You are Godly");
        } else if (level > 60) {
            System.out.println("You are pro");
        } else if (level > 40) {
            System.out.println("You are good");
        } else if  (level > 20){
            System.out.println("You are rookie");
        }
        if( level < 20){
            System.out.println("You need  more practice");
        }


        }


    }
