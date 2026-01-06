
import java.util.*;
public class Cellphone {
    void ring(){
        System.out.println("ringining");
    }
    void vibrate(){
        System.out.println("vibrating");
    }

    public static void main(String arg[]){
        Cellphone ob1=new Cellphone();
        ob1.ring();
        ob1.vibrate();

    }
}
