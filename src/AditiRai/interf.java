package AditiRai;

import java.sql.SQLOutput;

//public interface interf {
//    public void add(int a,int b);
//}
//class Demo implements interf {
//    public void add(int a, int b) {
//        System.out.println("sum:" + (a + b));
//    }
//}
//
//    class test1{
//    public static void main(String args[]){
//        interf i= new Demo();
//        i.add(10,20);

//class test1{
//    public static void main(String args[]){
//        interf i=(a,b)-> System.out.println("sum:"+(a + b));
//          i.add(10,20);
//          i.add(100,200);
//          i.add(500,1000);
//    }
//
//}

// if I have two another method so how  i invoked that methods like default and static method.

public interface interf{
    public void add(int a,int b);
    default void m1(){
        System.out.println("default method");
    }
    static void m2(){
        System.out.println("static method");
    }
}
class test{
    public static void main(String[] args){
        interf i =(a,b)-> System.out.println("sum:"+(a+b));
        i.add(10,20);
        i.m1();
        interf.m2();
    }
}



