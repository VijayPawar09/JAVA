package CodeWithHarry;
import java.util.Scanner;

public class conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        System.out.println("Enter you age:");
        
        if (age >= 18){
            System.out.println("Yes You can drive");
        }
        else{
            System.out.println("No You are not eligible for the drive!");
        }
    }
}
