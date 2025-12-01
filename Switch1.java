package CodeWithHarry;
import java.util.Scanner;

public class Switch1 {
    public static void main(String[] args) {
        System.out.println("Enter your age:");
        Scanner sc = new Scanner (System.in);
        int age = sc.nextInt();

        switch (age) {
            case 18:
                System.out.println("you are become adult");
                break;
            case 21:
                System.out.println("you are age to become married");
                break;
            case 60:
                System.out.println("you are retired now");
                break;
        default:
                System.out.println("Enjoy"); 
        }
    }
}
