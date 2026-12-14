package Arrays;

import java.util.Arrays;

public class Q12 {

//    Given an integer array arr and a non-negative integer k,
//    rotate the array to the right by k positions.
//
//    You must modify the original array in place.

    static void main() {
        int[] arr = {1,2,3,4,5,6,7,8};
//                  {8,7,6,5,4,3,2,1}
//                  {4,5,6,7,8,1,2,3}
//                  {4,5,6,7,8,1,2,3}
        int k = 13;

        System.out.println(Arrays.toString(rotateArray(arr, k)));
    }

    static int[] rotateArray(int[] arr, int k){
        if(arr == null || arr.length<1){
            throw new IllegalArgumentException("Array is null");
        }
        int n = arr.length;
        int index = k % n;
        if(index == 0){
            return arr;
        }
        System.out.println(index);
        for(int i=0; i<n/2; i++){
            swap(arr, i, n-1-i);
        }
        for(int i=0; i<index/2; i++){
            swap(arr, i, index-1-i);
        }
        for(int i=0; i<(n-index)/2; i++){
            swap(arr, index+i, n-1-i);
        }
        return arr;
    }

    static int[] swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        return arr;
    }

}
