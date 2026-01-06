public class staticLocalInstanceVariable {
    static String collegeName="ABC"; //static method decalre inside the class and using new keyword.
    int rollNo;//instance variable declare and belong to object. inside the class and
    String name;//instance variable
   public void display(){
        int x=10;//local varible because declare inside the method.
        System.out.println("local variable:"+x);
        System.out.println("static variable:"+collegeName);
        //System.out.println("instance variable:"+rollNo+" "+name);
    }

    public static void main(String args[]){
        staticLocalInstanceVariable s1= new staticLocalInstanceVariable();
        s1.display();


    }
}
