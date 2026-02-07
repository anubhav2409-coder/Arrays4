import java.util.*;
public class MissingNumber {
    public static int MissingNumber(int[] arr){
        int n=arr.length+1;
        int sum=n*(n+1)/2;
        int arrsum=0;
        for(int i=0; i<arr.length; i++){
        arrsum+=arr[i];
    }
    return sum-arrsum;
    }

   public static void main(String[] args) {
    int[] arr={1,2,4,5};
    System.out.println(MissingNumber(arr));
   } 
}
