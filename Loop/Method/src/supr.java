// class supr{
//    int a=10;
//   int  b=120;
// }
// class bhai extends supr{
//    int a=20;
//    void show(){
//
//        System.out.println( a);
//
//    }
// }

// class Chai extends supr{
//    int b=90;
//    void meth(){
//        System.out.println(super.b);
//    }
// }
//
// class test{
//     public static void main(String[] args) {
//        // Bhai oj =new Bhai();
//         Chai oj1 =new Chai();
//        // oj.show();
//         oj1.meth();
//     }
// }

//Method

 class supr{
    int a=10;
   int  b=120;
     void show(){

         System.out.println( "My name is kaajal");

     }
 }
 class bhai extends supr{

    void show(){
       super.show();
        System.out.println( "My surname is pandey");

    }
 }



 class test{
     public static void main(String[] args) {
         bhai oj =new bhai();

         oj.show();

     }
 }


