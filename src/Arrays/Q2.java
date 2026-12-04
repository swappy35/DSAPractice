package Arrays;

public class Q2 {
//
//    Given an integer array, find and return the largest element present in the array.
//    Input:  [10, 25, 5, 40, 15]
//    Output: 40

    static void main() {
        int[] arr =
//                {10, 25, 5, 40, 15}
//        {-10, -5, -20, -2}
        {12};
        System.out.println(largest(arr));

    }

    static int largest(int[] arr){
        if(arr.length == 1){
            return arr[0];
        }
        int largest = Integer.MIN_VALUE;
        for(int i=0; i< arr.length; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        return largest;
    }
}
