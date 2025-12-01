package CodeWithHarry;
import java.util.Scanner;

public class logical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       /*  boolean a = true;
        boolean b = false;
        boolean c = true;

        if (a && b){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }

        if (a || c){
            System.out.println("yes");
        }
        else{
            System.out.println("NO");
        }

        System.out.println(!a);
        System.out.println(!c); */

        int age ;
        System.out.println("Enter your age:");
        age = sc.nextInt();
        if (age > 56){
            System.out.println("experienced");
        }
        else if( age > 46){
            System.out.println("semi-experienced");
        }
        else if(age > 36){
            System.out.println("semi-semi experienced");
        }
        else{
            System.out.println("Not experienced");
        }


        
    }
}
