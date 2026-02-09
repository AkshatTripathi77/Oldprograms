public class VarArgs {
    public static int foo(int ...arr){
        int result = 0;
        for(int a:arr){
            result += a;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("ArArgs rocks BABY!!");
        System.out.println("Sum of 2 and 3 is " + foo(2,3));
        System.out.println("Sum of 2 and 3 and 4 is " + foo(2,3,4));
    }

}
