 class encapsulation {
    private int value;
    public void setValue(int x){//data abstraction
      value=x;
    }
    public int getValue() {
      return ++value;
    }
}
class B{
    public static void main(String[] args) {
       encapsulation obj=new encapsulation();
       obj.setValue(100);
        System.out.println(obj.getValue());
    }
}