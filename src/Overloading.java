public class Overloading{

static void change(int a){

        a = 98;
    }

static void change2(int[] arr){
    arr[0]= 98;
}
static void telljoke(){
    System.out.println("I invented an new word\n" + "Plagarism!");}

public static void main(String[] args) {
    telljoke();

    //Case 1 changing the Integer
    int x = 45;
    System.out.println("THe value of x after the change i :"  + x);
    // case 2 chang in array
    int[] marks = {56,78,90,97,95};
    change2(marks);
    System.out.println("The change in array after the change is :"+marks[0]);
}}




