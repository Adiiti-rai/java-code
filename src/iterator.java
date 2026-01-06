//ITERATOR-----------------------------------------------------------


//print all element using iterator interface.
// import java.util.*;
// public class iterator{
//     public static void main(String args[]){
//         List<String>l1= new ArrayList<>();
//         l1.add("A");
//         l1.add("B");
//         l1.add("C");
//         System.out.println(l1);
//         Iterator<String>it= l1.iterator();
//         while (it.hasNext()) {
//             String value= it.next();
//             System.out.println(value);
//         }


//     }
// }



//Remove specific element using iterator

// Remove specific element using iterator

// import java.util.*;

// public class iterator {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter the size: ");
//         int n = sc.nextInt();
//         sc.nextLine(); // ⭐ consume leftover newline

//         System.out.print("Enter the element to remove: ");
//         String str = sc.nextLine();

//         List<String> l1 = new ArrayList<>();

//         System.out.println("Enter the strings:");
//         for (int i = 0; i < n; i++) {
//             l1.add(sc.nextLine());
//         }

//         System.out.println("Before removal: " + l1);

//         Iterator<String> it = l1.iterator();
//         while (it.hasNext()) {
//             String value = it.next();
//             if (value.equals(str)) {
//                 it.remove();   // ✔ safe removal
//             }
//         }

//         System.out.println("After removal: " + l1);
//     }
// }


//LISTITERATOR----------------------
import java.util.*;
public class iterator{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
    }
}
