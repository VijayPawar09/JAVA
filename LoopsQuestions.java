package CodeWithHarry;
public class LoopsQuestions {
    public static void main(String[] args) {

        //PRACTICE PROBLEM 1
        // int n = 4;
        // for ( int i=n; i>0; i--){
        //     for (int j=0; j<i; j++){
        //         System.out.print("x");
        //     }
        //     System.out.print("\n");
        // }

        // PRACTICE PROBLEM 2
        int sum = 0;
        int n= 10;
        for (int i=0; i<=n; i++){
            sum = sum + (2*i);
        }
        System.out.println("sum of even number is:");
        System.out.println(sum);
    }
}
