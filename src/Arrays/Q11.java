package Arrays;
import java.util.Arrays;
public class Q11 {

//    Given an integer array containing positive and negative numbers,
//    find the contiguous subarray with the largest sum and return that sum.
//
//    A subarray must contain at least one element, and all its elements must be consecutive.

    static void main() {
        int[] arr =
                {-2,1,-3,4,-1,2,1,-5,4}
//        {5,4,-1,7,8}
//                {-3,-2,-5,-1}
//        {}
//                {-2,1,-3,4,-1,2,1,-5,4,9,2,-9}
//                {5,4,-20,2,3}
                ;

        System.out.println(Arrays.toString(maxSubArray(arr)));
    }

    private static int[] maxSubArray(int[] arr) {
        if (arr == null || arr.length==0) {
            throw new IllegalArgumentException("Exception");
        }
        else {
            int[] subArray = new int[3];
            int maxSum = arr[0];
            int sum = arr[0];
            int start = 0;
            int end = 0;
            int tempStart = 0;
            for (int i = 1; i < arr.length; i++) {
                if (sum + arr[i] > arr[i]) {
                    sum += arr[i];
                }
                else {
                    sum = arr[i];
                    tempStart = i;
                }

                if (maxSum < sum) {
                    maxSum = sum;
                    start = tempStart;
                    end = i;
                }
            }
            System.out.println(Arrays.toString(arr));
            subArray[0] = maxSum;
            subArray[1] = start;
            subArray[2] = end;
            return subArray;
        }
    }
}
