package Arrays;
import java.util.Arrays;
import java.util.HashMap;

public class Q8 {

//    Given an integer array arr and an integer target,
//    return the indices of two elements whose sum equals the target.
//
//    You may assume that exactly one valid solution exists,
//    and you cannot use the same element twice.

    static void main() {
        int[] arr =
//                {2,7,11,15} 9
//                {-3,4,3,90}
//                {1,5,8,10}
//                {3,3}
                {}
                ;
        int target = 0;
        System.out.println(Arrays.toString(twoSum(arr,target)));
    }

    static int[] twoSum(int[] arr, int target){
        if (arr.length<1){
            throw new NullPointerException("Aray under flow");
        }
        HashMap<Integer, Integer> buffer = new HashMap<>();
        int[] index = new int[2];
        for(int i=0; i<arr.length; i++){
            int complement = target - arr[i];
            if(!buffer.containsKey(complement)){
                buffer.put(arr[i], i);
            }
            else{
                index[0] = buffer.get(complement);
                index[1] = i;
                return index;
            }

        }
        return new int[0];
    }
}
