
import java.util.*;
public class inheritance {
    int id;
    String name;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    inheritance(){
        System.out.println("constructor called");
    }

    public static void main(String args[]){
        inheritance ob1= new inheritance();
        ob1.setId(5);
        ob1.setName("aditi rai");
        System.out.println(ob1.getId());
        System.out.println(ob1.getName());
    }

}






