import java.util.Scanner;
public class ps6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

// Question 1
//         float[] marks = {21.9f,30.3f,76.9f,45.6f,98.7f};
//    float sum =0f;
//    for(float element:marks){
//        sum = sum +element;
//
//    }
//        System.out.println("the sum of the array elements "+ sum);
//
//
//}
//      int [] marks = {12,34,56,78,90};
//        System.out.println(":Enter the number");
//        int a = sc.nextInt();
//        for(int element:marks){
//            if( a == element){
//                System.out.println("Number found"+ a);
//
//            }
//            else{
//                System.out.println("Number not found");
//                break;
//            }
//
//
//
//        }}}
//    # Question 5
//    int [] marks = {1,2,3,4,5,6,7,8,9,};
//    int l = marks.length;
//    int n = Math.floorDiv(l,2);
//    int temp = 0;
//    for(int i = 0;i<n;i++){
//        temp = marks[i];
//        marks[i]= marks[l-1-i];
//        marks[l-i-1]= temp;
//
//    }for(int element :marks)
//            System.out.print( element +" ");
//        }}

//  # Question 5
//        int[] marks = {1, 2, 3, 4, 5, 6, 7, 8, 9,};
//        int max = 0;
//        for (int e : marks) {
//            if (e > max) {
//             max = e;
//            }
//
//        }System.out.println(max);
//    }}
//       Question 7
//        int[] marks = { 1,2, 3, 4, 5, 6, 7, 8, 9};
//        int min = Integer.MAX_VALUE;
//        for (int e : marks) {
//            if (min>e) {
//                min= e;
//            }
//
//        }System.out.println(min);
//    }}
// QUESTION 8
        boolean isSorted= true;
        int[] marks = { 1,2, 3, 4, 5, 6, 7, 8, 9};

    for(int i=0;i<marks.length-1;i++){
       if(marks[i] >  marks[i+1]){
           isSorted = false;
           break;}}
       if(isSorted){
           System.out.println("Array is sorted");
       }else{
           System.out.println("Array is un-Sorted");

    }}}










