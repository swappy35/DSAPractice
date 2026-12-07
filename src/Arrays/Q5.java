package Arrays;

public class Q5 {
//    You are given an array containing n distinct numbers from the range 0 to n.
//
//    Exactly one number is missing. Find that missing number.

    static void main() {
        int[] arr =
//                {9, 6, 4, 2, 3, 5, 7, 0, 1}
//                  {1}
                    {3, 0, 1};

        System.out.println(missingNum(arr));
    }

    static int missingNum(int[] arr){
        int AP = ((arr.length)*(arr.length+1))/2;
        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum+=arr[i];
        }
        int missingNum = AP-sum;
        return missingNum;
    }


}
