// Arrays - Largest Element

// https://takeuforward.org/plus/dsa/problems/largest-element

import java.util.Scanner;

public class Largest {
    public static void main (int[] nums){
        Scanner sc = new Scanner(System.in);
        int largest = nums[0]; // First we are assuming that the first number in the list is the largest.
        for(int i =0; i<nums.length;i++){ // Loop goes on until i is less than biggest number in the list.
            if(nums[i]>largest){
                largest = nums[i];
            }

        }
            return largest;
    }

}
