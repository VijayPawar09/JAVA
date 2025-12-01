package CodeWithHarry;
import java.util.*;

public class Percentage {
    public static void main(String1 args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first subject marks:");
        int first = sc.nextInt();
        System.out.println("Enter a second subject marks:");
        int second = sc.nextInt();
        System.out.println("Enter a third subject marks:");
        int third = sc.nextInt();
        System.out.println("Enter a fourth subject marks:");
        int fourth = sc.nextInt();
        System.out.println("Enter a fifth subject marks:");
        int fifth = sc.nextInt();
        

        int sum = first + second + third + fourth + fifth;

        int percentage = sum / 5 ;

        System.out.println("Students Percentage is:" + percentage);
    }
}
