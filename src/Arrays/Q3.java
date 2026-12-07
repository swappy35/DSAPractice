package Arrays;


public class Q3 {

//    Given an integer array, find the second-largest distinct element.
//    Input:  {10, 20, 5, 8, 20, 15}
//    Output: 15
    static void main() {
        int[] arr =
//                {10, 20, 5, 8, 20, 15}
//        {10, 10, 10}
//        {-10, -20, -5, -30}
        {-0};
        System.out.println(secondLargest(arr));
    }

    static String secondLargest(int[] arr){
        if(arr.length == 0){
            throw new NullPointerException("Arr is null");
//            return "arr is null";
        }
        if (arr.length == 1){
            return "No second largest integer.";
        }
        Integer largest = Integer.MIN_VALUE;
        Integer secondLargest = Integer.MIN_VALUE;
        for(int i=0; i< arr.length; i++){
            if(largest<arr[i]){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(secondLargest<arr[i] && arr[i]<largest){
                secondLargest = arr[i];
            }
        }
        if (secondLargest == Integer.MIN_VALUE){
            return "No second largest value";
        }
        else
            return Integer.toString(secondLargest);
    }

}
