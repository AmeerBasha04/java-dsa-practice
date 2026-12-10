package arrays;

import java.util.Arrays;

public class LargestNumberInAnArray {

    public static void main(String[] args) {
        int[] a={5,8,7,2,9,1,3,5};
        System.out.println("Largest Number in an array by optimal :"+ optimal(a));
        System.out.println("Largest Number in an array by optimal :"+better(a));
        System.out.println("Largest Number in an array by optimal :"+brute(a));
    }

    public static int brute(int[] a){
        Arrays.sort(a);
        return a[a.length-1];
    }

    public static int optimal(int[] a){
        int largest=a[0];
        for(int i=0;i<a.length;i++){
            if(a[i]>largest){
                largest=a[i];
            }
        }
        return largest;
    }

    public static int better(int[] a){

        return 0;
    }
}
