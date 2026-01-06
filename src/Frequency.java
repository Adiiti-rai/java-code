//import java.util.*;
//public class Frequency {
//    public static void main(String[] args){
//        Scanner sc= new Scanner(System.in);
//        String s= sc.nextLine();
//        char[] arr= s.toCharArray();
//        Map<Character,Integer>map= new HashMap<>();
//        for(char ch:arr){
//            map.put(ch,map.getOrDefault(ch,0)+1);
//        }
//        System.out.println(map);
//
//    }
//}


//import java.util.*;
//public class Frequency{
//    public static void main(String args[]){
//        Scanner sc= new Scanner(System.in);
//        String str= sc.nextLine();
//        String[] word= str.split(" ");
//        HashMap<String, Integer>map= new HashMap<>();
//        for(String s: word){
//            map.put(s,map.getOrDefault(s,0)+1);
//
//        }
//        System.out.println(map);
//
//
//    }
//}

import java.util.*;
public class Frequency{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        String str= sc.nextLine();
        char[] arr= str.toCharArray();
        HashMap<Character,Integer>map= new HashMap<>();
        for(char ch:arr){
            map.put(ch,map.getOrDefault(ch,0)+1);

        }
        System.out.println("duplicates character ");
        for(char ch:map.keySet()){
            if(map.get(ch)>1){
                System.out.println(ch+ " "+ map.get(ch));
            }
        }
    }
}


