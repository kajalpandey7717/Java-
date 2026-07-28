import java.util.Scanner;
public class method {
    public void multiple(){
        for(int i=1;i<=10;i++){
            int ans=3*i;
            System.out.println("multiple of two:"+ans);
        }
    }
    void parameter(int x,int y){
        System.out.println("sum:"+x+y);
    }

    public static void printtwomultiple(){
         for(int i=1;i<=10;i++){
             int ans=2*i;
             System.out.println("multiple of two:"+ans);
         }
     }


    public static  void main(String []args){
        method obj=new method();
        obj.multiple();
        obj.parameter(5,7);
        System.out.println("hi ");
         printtwomultiple();


    }
}
