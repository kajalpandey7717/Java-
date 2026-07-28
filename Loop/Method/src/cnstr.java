//public class oops {
//    int a=10;
//    String b="Kajal";
//
//    void show(){
//        System.out.println("print a= " +a+ " b= " +b);
//    }
//
//    public static void main(String[] args) {
//        oops obj=new oops();
//        obj.show();
//    }
//}

////Constructor
//public class oops{
//  //constructor
//  oops(){
//        int a=5;  String b="kajal ";
//        System.out.println(a+ "  "+b);
//    }
//    void show(){
//        int a=9; int b=92;
//        int sum=a+b;
//        System.out.println(sum);
//    }
//
//    public static void main(String[] args) {
//        oops ref=new oops();
//        ref.show();
//
//    }
//}



//parametrized constructor
//public class cnstr{
//    cnstr(int x,int y){
//        System.out.println(x+""+y);
//
//    }
//
//    public static void main(String[] args) {
//        cnstr obj=new cnstr(100,23);
//    }
//}




//private construct

//class cnstr{
//    int a; String b; int c;
//    private cnstr() {
//        a=19; b ="skajal"; c=9;
//        System.out.println(a + b + c);
//    }
//
//    public static void main(String[] args) {
//        cnstr obj=new cnstr();
//    }
//}




//constructor overloading

//class cnstr{
//    cnstr(){
//
//    }
//    cnstr(int a,float b){
//        System.out.println(a+b);
//    }
//    cnstr(int b, double d){
//
//        System.out.println(b+d);
//    }
//
//    public static void main(String[] args) {
//        cnstr obj=new cnstr();
//        cnstr obj1=new cnstr(10,23.3);
//        cnstr obj2=new cnstr(23,12.3);
//
//
//
//    }
//}




//instance block
//class cnstr{
//    int a,b;
//    cnstr(){
//       a= 30; b=20;
//        System.out.println(a+""+b);
//    }
//    {
//        a=12;b=234;
//        System.out.println(a+""+b);
//    }
//}
//class b{
//    public static void main(String[] args) {
//        cnstr object=new cnstr();
//    }
//}


//Static block
class cnstr{
    int a,b;
    cnstr(){
       a= 30; b=20;
        System.out.println(a+""+b);
    }
    {
        a=12;b=234;
        System.out.println(a+""+b);

    }
    static{
        System.out.println("Learn coding");
    }
}
class b{
    public static void main(String[] args) {
        cnstr object=new cnstr();
    }}