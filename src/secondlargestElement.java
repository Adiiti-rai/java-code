import java.util.*;
public class secondlargestElement {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size");
        int n= sc.nextInt();
        if(n<2){
            System.out.println("second largest element is not possible");
        }
        int[] arr= new int[n];
        System.out.println("enter the error");
for(int i=0;i<n;i++){
    arr[i]= sc.nextInt();
}
int largest= Integer.MIN_VALUE;
int secondLargest= Integer.MIN_VALUE;

for(int i=0;i<n;i++){
    if(arr[i]>largest){
        secondLargest= largest;
        largest= arr[i];
    }
    else if(arr[i]>secondLargest && arr[i]!=largest){
    secondLargest= arr[i];
}
        }

        if(secondLargest==Integer.MIN_VALUE){
            System.out.println("no second largest element");
        }
        else{
            System.out.println(secondLargest);
        }
    }
    
}
