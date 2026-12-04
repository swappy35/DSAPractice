package Arrays;

public class Q1 {

    static void main() {
        int[] arr = {10, 20, 30, 50, 40};
        System.out.println(duplicate(arr));

    }
    //find duplicate

    static boolean duplicate(int[] arr){
        for (int i=0; i < arr.length; i++){
            for(int j=i+1; j<= arr.length-1; j++) {
                if (arr[i] == arr[j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
