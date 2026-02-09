public class method {
    static int logic(int x,int y){
        int z;
        if(x>y){
            z = x+y;
        }else{
            z=(x+y)*5;


    }
        return z;
    }

    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        int c = logic(a, b);
        int a1 = 5;
        int b1 = 4;
        int c1 = logic(a1,b1);
        System.out.println(c);
        System.out.println(c1);



    }



}





