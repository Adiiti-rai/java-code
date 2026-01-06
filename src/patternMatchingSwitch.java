
public class patternMatchingSwitch {
    public static void main(String[] args){
        //Object obj="Aditi Rai";
        //Object obj=2;
        //Object obj= null;
        Object obj= 3.14;
        switch(obj) {
            case String s -> System.out.println("String length:" + s.length());
            case Integer i -> System.out.println("Integer double:" + (i * 2));
            case null -> System.out.println("Object is null");
            default -> System.out.println("unknown type");
        }
        }
    }
//    Pattern Matching ke liye import kyo nahi chahiye?
//Kyunki:
//switch
//instanceof
//Object
//String
//Integer
// ye sab java.lang package ka part hain
//Aur rule ye hai:
//java.lang package automatically import ho jata hai
//Default is a “catch-all” case.
//Jab koi type match nahi hota, default run hota hai.