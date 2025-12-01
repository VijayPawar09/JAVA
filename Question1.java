package CodeWithHarry;
import java.util.Arrays;

public class Question1 {
    public static void main(String[] args) {
        int [] arr = {11,20,35,40,53,60};
    
        Arrays.sort(arr);
        int evenSum = 0; int oddSum = 0;

        for(int num : arr){
            if (num % 2 == 0){
                evenSum += num;
            }
            else{
                oddSum += num;
            }
        }

        System.out.println("Sum of eve number is: " + evenSum);
        System.out.println("Sum of odd number is: "+ oddSum);
        System.out.println(Arrays.toString(arr));
    }
}
