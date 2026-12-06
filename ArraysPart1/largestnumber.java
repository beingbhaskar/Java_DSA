package ArraysPart1;
import java.util.*;
public class largestnumber {
    public static int largestNumber(int[] arr){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int[] arr={1,2,6,3,5};
        int largest=largestNumber(arr);
        System.out.println("Largest number is : "+largest);
    }
}
