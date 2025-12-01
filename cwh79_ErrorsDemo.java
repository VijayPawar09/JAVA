package CodeWithHarry;
import java.util.*;

public class cwh79_ErrorsDemo {
    public static void main(String[] args) {
        //Syntax Error:
        //int a = 36  //missing semicolon

        //Logical Error:
        //Prime number from 1 to 10
        System.out.println(2);
        for (int i=1; i<21; i++){
            System.out.println(2*i+1);
        }

        //Run-time Error:
        int k;
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        System.out.println("Integer part of 1000 divided by k is " + 1000/k);
    }
}
