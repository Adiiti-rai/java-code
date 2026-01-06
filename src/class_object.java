

// why we need class and object?
// so, someone told me to write the name ,rollno and coursename of the students.
// so for one students it's easy we use three variable and write the code
// but for 100 students we would have to create separate variable its not easy
// and looks like messy,repetitive and very hard to manage so that moment we
// need class and object.class allow us to create single template and describes
// what a object looks like and using one template you can create any
// number of objects.
// so to avoid the repetitive  code,to make program organised, and to reuse logic
// we need class and object.
// Eg======FOR ONE STUDENT


//import java.util.*;
//    public static void main(String args[]) {
//        int id = 2;
//        String name = "Aditi";
//        String course_name = "cs";
//        System.out.println(id);
//        System.out.println(name);
//        System.out.println(course_name);
//    }


//FOR 100 STUDENTS;   ====using class


//import java.util.*;
//public class class_object{
//    int id=10;
//    String name;
//    String course_name;
//    public static void main(String args[]){
//        class_object s1= new class_object();
//        class_object s2= new class_object();
//        class_object s3= new class_object();
//    s1.id=5;
//    s1.name= "Ankit";
//    s1.course_name= "java";
//        s2.id=50;
//        s2.name= "Ankitaa";
//        s2.course_name= "javaaa";
//        s3.id=500;
//        s3.name= "Ankitaa";
//        s3.course_name= "javaaaaa";
//        System.out.println(s1.id);
//        System.out.println(s1.name);
//        System.out.println(s1.course_name);
//        System.out.println(s2.id);
//        System.out.println(s2.name);
//        System.out.println(s2.course_name);
//        System.out.println(s3.id);
//        System.out.println(s3.name);
//        System.out.println(s3.course_name);
//
//    }
//}


import java.util.*;
public class class_object{
    int id;
    String name;
    String course_name;
    public static void main(String args[]){
        class_object ob1= new class_object();
        ob1.id=0;

    }
}



