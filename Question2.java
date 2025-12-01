package CodeWithHarry;
public class Question2 {
    public static void main(String[] args) {
        int[] arr = {23,53,21,55,7};

        int k =3;

        int[] largest = new int[k];
        int[] indices = new int[k];

        for (int i=0; i<k; i++){
            largest[i] = Integer.MIN_VALUE;
            indices[i] = -1;
        }
        for (int i=0; i< arr.length; i++){
            for (int j=0; j<k; j++){
                if (arr[i] > largest[j]){
                    for (int shift = k-1; shift > j; shift --){
                        largest [shift]  = largest [shift-1];
                        indices [shift] = indices[shift-1];
                    }
                    largest[j] = arr[i];
                    indices[j] = i;
                    break;
                }
            }
        }
        System.out.println(k + "-th largest number is: " + largest[k-1]);
        System.out.println("Index in original array" + indices[k-1]);

    }
}




// for(int i=0; i<5; i++){
//     for (int j=0; j<=i; j++){
//         System.out.print("*");
//     }
//     System.out.println();
// }