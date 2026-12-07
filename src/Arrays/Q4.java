package Arrays;

import java.util.Arrays;

public class Q4 {

//    Given an integer array, reverse its elements in place without using another array or Java's
//    built-in reverse methods.
    static void main() {
        int[] arr = {1};
        System.out.println(Arrays.toString(reverse(arr)));
    }

    static int[] reverse(int[] arr){
        int temp = 0;
        int n = arr.length;
        for(int i=0; i< n/2; i++){
            temp = arr[i];
            arr[i] = arr[n-1-i];
            arr[n-1-i] = temp;
        }
        return arr;
    }

}
