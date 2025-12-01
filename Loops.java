package CodeWithHarry;
public class Loops {
    public static void main(String args[]){
        // int i = 1;
        // while (i <= 10){
        //     System.out.println(i);
        //     i++;
        // }

        // int b = 1;
        // do {
        //     System.out.println(b);
        //     b ++;
        // }while(b <= 5 );
        

        // // for printing first 5 odd numbers
        // int n=5;
        // for (int i=0; i<=n; i++){
        //     System.out.println(2*i+1);
        // }

        // int n = 10;
        // for (int i=10; i >= 0; i--){
        //     System.out.println(i);
        // }

        //Break And Continue:

        //for for loop

        // for (int i=0; i<5; i++)    {
        //     System.out.println(i);
        //     System.out.println("Java Is Great");

        //     if (i ==2 ){
        //         System.out.println("End the loop");
        //         break;
        //     }
        // }
        // System.out.println("Loops ends here");

        // do-while loop
        // int i=0;
        // do {
        //     System.out.println(i);
        //     System.out.println("java is great");
        //     if (i == 2){
        //         System.out.println("ending the loop");
        //         break;
        //     }
        //     i++;
        // }while(i<5);
        // System.out.println("Loop ends here");

        
        // for (int i=0; i<5; i++)    {
        //     if (i ==2 ){
        //         System.out.println("End the loop");
        //         continue;
        //     }
        //     System.out.println(i);
        //     System.out.println("Java Is Great");
        // }
        

        int i = 0;
        do{
            i++;
            if ( i ==2 ){
                System.out.println("Continue the loop");
                continue;
                
                
            } System.out.println(i);
            System.out.println("continuing the loop using continue statement");
            
        }while (i<5);
            System.out.println("loop ends here");
        

        

    }
}
