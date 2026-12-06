package ArraysPart1;

public class binarysearch {
    public static int binarySearch(int[] arr,int key){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=end+(start-end)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10,12,14,16};
        int key=16;
        int index=binarySearch(arr,key);
        if(index==-1){
            System.out.println("Element not found!");
        }
        else{
            System.out.println("Element found at index: "+index);
        }
    }
}
