

import java.sql.SQLOutput;
import java.util.*;
public class Employe {
    int Salary;
    String name;
    public int getSalary(){
     return Salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
     name=n;
    }
    public static void main(){
        Employe aditi= new Employe();
        aditi.Salary=5000;
        aditi.setName("kartik");
        System.out.println(aditi.getSalary());
        System.out.println(aditi.getName());


    }


}
