//Single inheritance
//public class inheritance {
//    int roll;
//    String name;
//    int marks;
//
//    public static void main(String[] args) {
//        ankit obj = new ankit();
//        obj.data();
//        obj.details();
//
//    }
//
//    void data() {
//        System.out.println("Enter the Name ,Roll no. ,marks");
//    }
//}
//
//class ankit extends inheritance {
//    void details() {
//        roll = 1;
//        name = "Ankit";
//        marks = 123;
//        System.out.println(roll + name + marks);
//    }
//
//
//}

//Multiple inheritance


//class A{
//    int a,b,c;
//    void add(){
//        a=10;b =12;
//        c=a+b;
//        System.out.println("print addition=" +c);
//    }
//    void sub(){
//        a=220; b=13;
//        c=a-b;
//        System.out.println("subraction"+c);
//    }
//}
//
//class B extends A{
//    void mul(){
//        a=20;b=12;
//        c=a*b;
//        System.out.println("Multiplication"+c);
//    }
//    void div(){
//        a=24;b=12;
//        c=a/b;
//        System.out.println("division"+c);
//    }
//}
//
//class C extends B{
//    void rem(){
//        a=23;b=13;
//        c=a%b;
//        System.out.println("remainder"+c);
//    }
//}
//class test{
//    public static void main(String[] args) {
//        C obj =new C();
//        obj.add();
//        obj.mul();
//        obj.sub();
//        obj.div();
//        obj.rem();
//
//    }
//
//}

//Hierachial inheritance

class D {
    void input(){
        System.out.println("Enter you name ");
    }
}
class E extends D{
    void middle(){
        System.out.println("my name is kajal ");
    }
}
class F extends D{
    void output(){
        System.out.println("My surname is pandey");
    }

}

class test1{
    public static void main(String[] args) {
        E obj1=new E();
        F obj2=new F();
        obj1.input();
        obj1.middle();
        obj2.input();
        obj2.output();

    }
}