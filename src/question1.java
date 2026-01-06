//find and print the sum of all even numbers in a list of integers.
import java.util.*;
public class question1 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size");
        int n= sc.nextInt();
        List<Integer>list= new ArrayList<>();
        System.out.println("enter the list of element");
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        int sum=0;
        for(int num:list){
            if(num%2==0){
                sum= sum+num;
            }
        
        }
        System.out.println(sum);

    }
    
}
