package Arrays;

import java.util.Arrays;

public class Q6 {

//    Given an integer array, move all zeros to the end while maintaining
//    the relative order of the non-zero elements.
//
//    You must modify the original array without creating another array.
//Input	Expected output
//    {0, 1, 0, 3, 12}	            {1, 3, 12, 0, 0}
//    {1, 2, 0, 0, 5}	            {1, 2, 5, 0, 0}
//    {0, 0, 0}	                    {0, 0, 0}
//    {1, 2, 3}	                    {1, 2, 3}
//    {0, -1, 0, -5, 8}         	{-1, -5, 8, 0, 0}
    static void main() {
        int[] arr =
                {0, 1, 0, 3, 12, 0, 0, 0, 0, 0, 1, 0}
//        {1, 2, 0, 0, 5}
                ;
        System.out.println(Arrays.toString(shiftZeroes(arr)));
    }

    static int[] shiftZeroes(int[] arr){
        int j = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] != 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;
    }

}
