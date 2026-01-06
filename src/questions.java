// import java.util.*;
// public class questions{
//     public static void main(String[]args){
//         Scanner sc= new Scanner (System.in);
//             int n= sc.nextInt();
//             int x= sc.nextInt();
//             int []arr= new int[n];
//             for(int i=0;i<n;i++){
//                 arr[i]= sc.nextInt();

//             }
//             for(int i=0;i<n;i++){
//             if(arr[i]==x){
//                 System.out.println("x is present:" + i);
//             }
//                 else {
//                     System.out.println("x is not present");

//                 }
//             }
//         }

//         }
    
// import java.util.*;
// public class questions{
//     public static void main(String[] args){
//         Scanner sc= new Scanner(System.in);
//         String str= sc.nextLine();
//         String revs= " ";
//         for(int i=str.length()-1;i>=0;i--){
//             revs= revs+str.charAt(i);


//         }
//         System.out.println(revs);
//     }

// }

// 

// 


// import java.util.*;
// public static void main(String args[]){
//     Scanner sc= new Scanner(System.in);
//     int n= sc.nextInt();
//     int original_value= n;
//     int reverse=0;
//     while(n!=0){
//         int digit= n%10;
//         reverse= reverse*10+digit;
//         n= n/10;
//         if(original_value==reverse){
// System.out.println("palindrome");
//         }
//         else{
//             System.out.println("not palindrome");
//         }
//     }
// }

import java.util.*;
public class questions{
public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
int n= sc.nextInt();
boolean isPrime= true;
if(n<=1){
    System.out.println("not eligible");
}
for(int i=2;i<n/2;i++){
    if(n%1==0){
        isPrime= false;
    }
}

    if(isPrime){
        System.out.println("prime");
    }
    else{
        System.out.println("not prime");
    }
}
}