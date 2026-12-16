package Arrays;

import java.util.Arrays;

public class Q14 {

    static void main() {
        int input = 100;
        System.out.println(Arrays.toString(solve(input)));
    }
    static int[] solve(int input) {
        if (input == 1){
            return new int[0];
        }
        int[] prime = new int[input];
        int k = 0;
        for(int i=2; i<=input; i++){
            if(checkDivisibility(i)){
                prime[k++] = i;
            }
        }
        return fillPrimeArray(prime, k);
    }

    private static int[] fillPrimeArray(int[] prime, int k) {
        return Arrays.copyOfRange(prime, 0, k);
    }

    static boolean checkDivisibility(int i){
        for(int j=i/2; j>1; j--){
            if(i%j==0){
                return false;
            }
        }
        return true;
    }
}
