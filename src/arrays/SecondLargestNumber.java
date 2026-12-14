package arrays;

import java.util.Arrays;

/**
 * Problem Name : SecondLargestNumber
 * <p>
 * Description :
 * Write the problem statement here.
 * <p>
 * Author       : Ameer Basha
 * Created Date : 12/13/2026
 * Created Time : 9:51 PM
 * <p>
 * Approaches:
 * 1. Brute Force
 * 2. Better Approach
 * 3. Optimal Approach
 */

public class SecondLargestNumber {

    public static void main(String[] args) {

        int[] a = {5, 8, 7,8, 2, 9, 1, 3, 5};

        System.out.println("====== " + "SecondLargestNumber" + " ======");
        System.out.println("Array : "+Arrays.toString(a));

        System.out.println("Brute Force : " + bruteForce(a));
        System.out.println("Better      : " + betterApproach(a));
        System.out.println("Optimal     : " + optimalApproach(a));
    }

    /**
     * Approach 1: Brute Force
     * <p>
     * Explanation:
     * <p>
     * Time Complexity : O(?)
     * Space Complexity: O(?)
     */
    public static int bruteForce(int[] a) {

        Arrays.sort(a);
        int secondLargest=a[a.length-1];

        for(int i=a.length-2;i>=0;i--){
            if(a[i]!=secondLargest){
                secondLargest=a[i];
            }
        }
        return secondLargest;
    }

    /**
     * Approach 2: Better Approach
     * <p>
     * Explanation:
     * <p>
     * Time Complexity : O(?)
     * Space Complexity: O(?)
     */
    public static int betterApproach(int[] a) {

        return 0;
    }

    /**
     * Approach 3: Optimal Approach
     * <p>
     * Explanation:
     * <p>
     * Time Complexity : O(?)
     * Space Complexity: O(?)
     */
    public static int optimalApproach(int[] a) {
        int secondLargest=0;
        int larest=a[0];
        for(int i=1;i<a.length-1;i++){
            if(a[i]>larest){
                secondLargest=larest;
                larest=a[i];
            }
            else if(a[i]>secondLargest && a[i]<larest){
                secondLargest=a[i];
            }
        }
        return secondLargest;
    }
}
