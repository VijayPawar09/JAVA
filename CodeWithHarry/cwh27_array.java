package CodeWithHarry;
public class cwh27_array {
    public static void main(String[] args) {
        String [] students = {"Ajay", "Shubham", "Kedar", "Jay"};

        System.out.println(students[1]);
        System.out.println(students.length);

        // //displaying the array using loop
        // for (int i=0; i<students.length; i++){
        //     System.out.println(students[i]);
        // }

        //displaying the array in reverse order 
        // for (int i=students.length-1; i>=0; i--){
        //     System.out.println(students[i]);
        // }

        //displaying the array using for-each loop 
        for (String element:students){
            System.out.println(element);
        }
    }
        
}
