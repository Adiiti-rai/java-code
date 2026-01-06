import java.util.*;

class Bank {
    void rateOfInterest() {
        System.out.println("rate of interest is 5%");
    }
}
    class SBI extends Bank{
    //@override
        void rateOfInterest(){
            System.out.println("rate of interest is 10%");
        }
    }
    class PNB extends Bank{
    //@override
    void rateOfInterest(){
        System.out.println("rate of interest is 20%");
    }
}


public class overriding {
    public static void main(String args[]){
        Bank obj= new Bank();
        SBI obj1= new SBI();
        PNB obj2= new PNB();
        obj.rateOfInterest();
        obj1.rateOfInterest();
        obj2.rateOfInterest();

    }
}
