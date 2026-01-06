
import java.util.*;
public interface Operation {
    public int add(int a,int b);
}
class test{
    public static int add(int a,int b){
        return (a+b);
    }
    public static int sub(int a,int b){
        return  (a-b);
    }
}


public static void main(String[] args){
    Operation op= test::add;
        System.out.println(op.add(10,20));
    }