//Method overloading
//public class poly{
//    void add(){
//        int a=10,b=23,c;
//        c=a+b;
//        System.out.println(c);
//    }
//    void add(int x,int y){
//        int c;
//        c=x+y;
//        System.out.println(c);
//    }
//    void add(int x,double y){
//        double c;
//        c=x+y;
//        System.out.println(c);
//    }
//
//    public static void main(String[] args) {
//        poly obj=new poly();
//        obj.add();
//        obj.add(34,23);
//        obj.add(34,34.2);
//    }
//}


//Method overriding
class shape{
    void draw(){
        System.out.println("cannot say shape type ");
    }
}
class square extends shape{
    @Override
     void draw(){
         System.out.println("Square shape ");
     }
}

class Demo{
    public static void main(String[] args) {
        shape obj=new square();
        obj.draw();
    }
}