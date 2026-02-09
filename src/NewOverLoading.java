public class NewOverLoading {
    static void foo(int a, int b){
       a = 3000;
        System.out.println("Hello! Good morning bro"  + a);
    }
    static void foo(){
        System.out.println("Good morning");
    }
    static void foo(int b){
        System.out.println(" Hello bro Wake up already ");
    }

    public static void main(String[] args) {


    foo();
    foo(2,4);
    foo(6);


}}
