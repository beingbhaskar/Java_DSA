package ArraysPart1;

public class pairsarray {
    public static void pairsArray(int[] arr){
        int tp=0;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+curr+","+arr[j]+") ");
                tp++;
            }
            System.out.println();
        }
        System.out.println("The total number of Pairs in an array is : "+tp);
    }
    public static void main(String[] args) {
        int[] arr={2,4,6,8,10};
        pairsArray(arr);
    }
}
