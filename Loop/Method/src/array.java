import java.util.Scanner;
public class array {
    public static void main(String[] args) {

    /*    //declaration
        int arr[];
        //allocation
        arr=new int[5];
        //initisation
        int brr[]={2,3,4,5};
        System.out.println("value at 0 index"+ brr[0]);
        System.out.println("value at 1 index"+ brr[1]);
        System.out.println("value at 3 index"+ brr[2]);
//for loop
        int n=brr.length;
        for(int i=0;i<=n-1;i++){
            System.out.println(brr[i]);
        }
     //   for each loop
         for(int val:brr){
             System.out.println(val);
         }

        //taking input in array

        int brr[]={2,3,4,5};
        int n=brr.length;
        int drr[]=new int[5];
         Scanner sc=new Scanner(System.in);
         for(int i=0;i<=n-1;i++){
             System.out.println("provide input for index "+i);
             brr[i]=sc.nextInt();
         }
         //print
        System.out.println("your array contain:");
         for(int value:brr){
             System.out.println(value);
         }

*/

//        //print sum of array
//        int arr[]={2,4,5,6,4};
//        int sum=0;
//        int n=arr.length;
//        for(int i=0;i<=n-1;i++){
//            int value=arr[i];
//            sum=sum+value;
//
//        }
//        System.out.println(sum);
//    }

        //maximum value of array

//        int arr[]={3,5,6,12,34};
//        int n=arr.length;
//        int maxValue=arr[0];
//        for(int i=0;i<=n-1;i++){
//            if (maxValue<arr[i]){
//                maxValue=arr[i];
//            }
//
//        }
//        System.out.println(maxValue);

        //Minimum value
//          int arr[]={2,4,6,1,4};
//          int n=arr.length;
//          int minValue=arr[0];
//          for(int i=0;i<n-1;i++){
//              if (arr[i]<minValue){
//                  minValue=arr[i];
//
//              }
//          }
//        System.out.println(minValue);



        //2D ARRAY
        //TAKING INPUT
//        int arr[][];
//        arr=new int[3][4];
//        Scanner sc=new Scanner(System.in);
//        for(int i=0;i<=arr.length-1;i++){
//            for(int j=0;j<arr[0].length-1;j++){
//                System.out.println("print value for " +i+ " print value of "+j);
//                arr[i][j]=sc.nextInt();
//
//            }

        //      }

        //sum of 2D ARRAY
        int arr[][]={{1,2,3},{4,5,6}};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                int value=arr[i][j];
                sum=sum+value;
            }
        }
        System.out.println(sum);

        //multiplication
        int brr[][]={{1,2,3},{4,5,6}};
        int mul=1;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                int value=arr[i][j];
                mul=mul*value;
            }
        }
        System.out.println(mul);

}}
