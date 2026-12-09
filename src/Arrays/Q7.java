package Arrays;

import java.util.Arrays;

public class Q7 {

//    Given an integer array sorted in non-decreasing order,
//    remove the duplicates in place such that each unique element appears only once.
//
//    Return the number of unique elements (k).
//
//    The first k elements of the modified array must contain the unique elements
//    in their original sorted order. Elements beyond k do not matter.
//

    static void main() {
        int[] arr =
//                {0,0,1,1,2,2,3,4}
//        {-3,-3,-1,0,0}
                {1,1,1,1}        ;

        System.out.println(sortedArray(arr));
    }

    private static int sortedArray(int[] arr) {
        int j=0;
        for(int i=1; i<arr.length; i++){
            if(arr[j] != arr[i]){
                j++;
                arr[j] = arr[i];
            }
        }
        return j+1;
    }
}
