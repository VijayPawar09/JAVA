package CodeWithHarry;
public class cwh29_practice_set6 {
    public static void main(String[] args) {

        //1. addition of 5 subjects marks 
        // float [] marks = {4.6f, 9.7f, 8.5f, 7.4f,91.3f};
        
        // float sum = 0;
        // for (float element:marks){
        //     sum = sum + element;
        // }
        // System.out.println("The addition of marks is: " + sum);

        //2. checks the particular elemnt present in the array or not 
       /*   float [] marks = {4.6f, 9.7f, 8.5f, 7.4f,91.3f};
         float num = 9.0f;
          boolean isInArray = false;

        for (float element:marks){
            if (num == element){
                isInArray = true;
                break;
            }
        }
        if (isInArray){
            System.out.println("the value present in the array");
        }
        else{
            System.out.println("the value is not present in the array");
        }
        */

        // avg of marks using for each loop
      /*   float [] marks = {98.4f, 78.4f, 93.4f, 88.4f, 78.3f};
        float sum = 0;
        for (float element:marks){
           sum = sum + element; 
        }
        System.out.println("the avg of marks is:" + sum/marks.length);
        */

        // add two matrices of size 2*3  
       /* int [][] mat1 = {{1 ,3, 5},
                         {5,3,2}};
        int [][] mat2 = {{4,6,3}, 
                         {3,8,9}};
        int [][] result = {{0,0,0}, 
                      {0,0,0}};

        for (int i=0; i<mat1.length; i++){
            for (int j=0; j<mat1[i].length; j++){
                System.out.format("Setting value for i=%d and j=%d\n", i,j);
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
        }
        for (int i=0; i<mat1.length; i++){
            for (int j=0; j<mat1[i].length; j++){
                System.out.print(result[i][j] + " ");
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
            System.out.println(" ");
        }
            */

        // reverse a array 
        // int [] arr = {1,2,3,4,5,6};
        // int l = arr.length;
        // int n = Math.floorDiv(l, 2);
        // int temp;

        // for (int i=0; i<n; i++){
        //     //swap a[i] and a[l-i-1]
        //     // a b temp
        //     // |4|  |3| ||
            
        //     temp = arr[i];
        //     arr[i] = arr[l-i-1];
        //     arr[l-i-1] = temp;
        // }
        // for (int element:arr){
        //     System.out.print(element + " ");
        // }

        // find out maximum element in array 
        // int [] arr = {23,54,322,66,78};
        // int max = arr[0];

        // for (int e:arr){
        //     if (e>max){
        //         max = e;
        //     }
        // }
        // System.out.println(max);


        // check the array is sorted or not 
        boolean isSorted = true;
        int [] arr = {1,56,785,23,21,12};
        for (int i=0; i<arr.length-1; i++){
            if (arr[i] > arr[i+1]){
                isSorted = false;
                break;
            }
        }
        if (isSorted){
            System.out.println("The array is sorted");
        }
        else{
            System.out.println("the array is not sorted");
        }
    }
}
